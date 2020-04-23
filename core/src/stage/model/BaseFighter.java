package stage.model;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;

/**
 * An entity subclass that defines and contains the characteristics of a fighter
 *
 */
public class BaseFighter extends BaseEntity implements Fighter{
    private Direction currentDirection;
    private Status currentStatus;
    private float damage;
    private final String folderName;
    private final String namePlayer;
    private Timer.Task resetStatusHit = new Task() {
        @Override
        public void run() {
            setCurrentStatus(Status.IDLE);
            body.setLinearVelocity(0, 0);
        }
    };
    
    public BaseFighter(Vector2 position, float width, float height, World world,final Direction initialDirection,String nameFolder,String namePlayer) {
        super(position, width, height, BodyType.DynamicBody, world);
        this.body.setUserData(this);
        this.currentStatus = Status.IDLE;
        this.currentDirection = initialDirection;
        this.folderName = nameFolder;
        this.namePlayer = namePlayer;
        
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

    public void setHit(float damage, Vector2 direction) {
        this.damage += damage;
        setCurrentStatus(Status.HIT);
        if (resetStatusHit.isScheduled()) {
            resetStatusHit.cancel();
        }
        Timer.schedule(resetStatusHit, 0.3f + this.damage / 100);
        
        float speed = (float) Math.pow(this.damage, 1.3);
        body.setLinearVelocity(direction.x * speed, direction.y * speed);
    }
    
    public String getFolderName() {
        return this.folderName;
    }

	public String getNamePlayer() {
		return this.namePlayer;
	}
 
	public void setStatus(final Status currentStatus, final Direction currentDirection) {
		this.currentStatus = currentStatus;
	    this.currentDirection = currentDirection;
	}

}
