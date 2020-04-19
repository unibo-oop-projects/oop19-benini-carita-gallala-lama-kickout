package com.mygdx.game;

import java.awt.Point;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;
import com.badlogic.gdx.physics.box2d.World;

public class Player extends GenericEntity{
	
	private boolean currentDirection; // true destra - false sinistra
	private Status currentStatus;
	private float damage;
	
	Timer.Task resetStatusHit;
	
	public Player(Point point, float width, float height, BodyType type, World world, float friction, boolean initialDirection) {
		super(point, width, height, type, world, friction);
		this.currentDirection = initialDirection;
		this.currentStatus = Status.IDLE;
		this.getBody().setUserData(this);
		
		resetStatusHit = new Task() {
			@Override
			public void run() {
				setCurrentStatus(Status.IDLE);
			}
		};
		
	}

	public boolean getCurrentDirection() {
		return this.currentDirection;
	}

	public void setCurrentDirection(boolean currentDirection) {
		this.currentDirection = currentDirection;
	}

	public Status getCurrentStatus() {
		return this.currentStatus;
	}

	public void setCurrentStatus(Status currentStatus) {
		this.currentStatus = currentStatus;
	}

	@Override
	public Body getBody() {
		return super.getBody();
	}

	public void setHit(float damage, boolean direction) {
		this.damage += damage;
		if (resetStatusHit.isScheduled()) {
			resetStatusHit.cancel();
		}
		setCurrentStatus(Status.HIT);
		Timer.schedule(resetStatusHit, 0.3f+(this.damage/100));
		this.getBody().setLinearVelocity(direction? 25+damage : -(25+damage), 60f);
	}
	
	public boolean isOut() {
		float currentX = this.getBody().getPosition().x;
		float currentY = this.getBody().getPosition().y;
		if(currentX > 0 || currentX < Gdx.graphics.getWidth() || currentY > 0 || currentY < Gdx.graphics.getHeight()) {
			return false;
		}else{
			return true;
		}
	}
	
}
