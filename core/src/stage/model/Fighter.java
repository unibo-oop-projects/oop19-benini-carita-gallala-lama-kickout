package stage.model;

import java.awt.Point;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;

import stage.view.StageView.StageBounds;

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
    

    public Fighter(Point point, float width, float height, World world,final Direction initialDirection,String nameFolder,String namePlayer) {
        super(new Vector2(point.x, point.y), width, height, BodyType.DynamicBody, world);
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

    public void setHit(float damage, Vector2 direction) {
        this.damage += damage;
        if (resetStatusHit.isScheduled()) {
            resetStatusHit.cancel();
        }
        setCurrentStatus(Status.HIT);
        Timer.schedule(resetStatusHit, 0.3f + this.damage / 100);
        float speed = (float) Math.pow(this.damage, 1.3);
        System.out.println("Damage " + speed);
        this.getBody().setLinearVelocity(direction.x * speed, direction.y * speed);
    }
    
    @Override
    public boolean isOut(StageBounds bounds) {
        float pX = this.getBody().getPosition().x;
        float pY = this.getBody().getPosition().y;
        if ((bounds.x1 <= pX && pX <= bounds.x2) && (bounds.y1 <= pY && pY <= bounds.y2)) {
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
