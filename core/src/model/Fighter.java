package model;

import java.awt.Point;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;

/**
 * An entity subclass that defines and contains the characteristics of a fighter
 *
 */
public class Fighter extends Entity {
    private Direction currentDirection;
    private Status currentStatus;
    private float damage;
    private Timer.Task resetStatusHit;
    private final String folderName;
    private final String namePlayer;
    

    public Fighter(Point point, float width, float height, BodyType type, World world,final Direction initialDirection,String nameFolder,String namePlayer) {
        super(new Vector2(point.x, point.y), width, height, type, world);
        this.currentStatus = Status.IDLE;
        this.currentDirection = initialDirection;
        this.getBody().setUserData(this);
        this.folderName = nameFolder;
        this.namePlayer = namePlayer;
        resetStatusHit = new Task() {
            @Override
            public void run() {
                setCurrentStatus(Status.IDLE);
                getBody().setLinearVelocity(0, 0);
            }
        };
    }
    
    public Status getCurrentStatus() {
        return this.currentStatus;
    }

    public void setCurrentStatus(final Status currentStatus) {
        this.currentStatus = currentStatus;
    }

    public Direction getCurrentDirection() {
        return this.currentDirection;
    }

    public void setCurrentDirection(final Direction currentDirection) {
        this.currentDirection = currentDirection;
    }

    public void setStatus(final Status currentStatus, final Direction currentDirection) {
        this.currentStatus = currentStatus;
        this.currentDirection = currentDirection;
    }

    public void setHit(float damage, Direction direction) {
        this.damage += damage;
        if (resetStatusHit.isScheduled()) {
            resetStatusHit.cancel();
        }
        setCurrentStatus(Status.HIT);
        Timer.schedule(resetStatusHit, 0.3f + this.damage / 100);
        this.getBody().setLinearVelocity(getCurrentDirection().equals(Direction.LEFT) ? 25 + damage : - (25 + damage), 60f);
    }
    
    @Override
    public boolean isOut(OrthographicCamera camera) {
        float currentX = this.getBody().getPosition().x- ((camera.viewportWidth*(1-camera.zoom))/2);
        float currentY = this.getBody().getPosition().y- ((camera.viewportHeight*(1-camera.zoom))/2);
        if(currentX > 0 && currentX < (camera.viewportWidth*camera.zoom) && currentY > 0 && currentY < (camera.viewportHeight*camera.zoom)) {
            return false;
        }else{
            return true;
        }
    }

    public String getFolderName() {
        return this.folderName;
    }

	public String getNamePlayer() {
		return this.namePlayer;
	}
    
}
