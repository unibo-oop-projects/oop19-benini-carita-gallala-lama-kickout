package model;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;
import java.awt.Point;


public class Fighter extends Entity {
    //Contiene gli stati possibili del player
    private boolean currentDirection; //TRUE Destra FALSE sinistra
    //Ricorda il verso in cui il player sta andando
    private Status currentStatus;
    private float damage;
    private Timer.Task resetStatusHit;
    private String name;

    public Fighter(Point point, float width, float height, BodyType type, World world, float friction,final boolean initialDirection,String name) {
        super(new Vector2(point.x, point.y), width, height, type, world, friction);
        this.currentStatus = Status.IDLE;
        this.currentDirection = initialDirection;
        this.getBody().setUserData(this);
        this.name = name;
        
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

    public boolean getCurrentDirection() {
        return this.currentDirection;
    }

    public void setCurrentDirection(final boolean currentDirection) {
        this.currentDirection = currentDirection;
    }

    public void setStatus(final Status currentStatus, final boolean currentDirection) {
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
        float velocity = 100 + damage;
        this.getBody().setLinearVelocity(direction.x * velocity, direction.y * velocity);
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

    public String getName() {
        
        return this.name;
    }
}
