package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.BodyDef.*;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;

import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;
import java.awt.Point;
public class GenericPlayer extends GenericEntity{

	//Contiene gli stati possibili del player
	
		private boolean currentDirection; //TRUE Destra FALSE sinistra
		//Ricorda il verso in cui il player sta andando
		private Status currentStatus;
		
		private float damage;
		
		Timer.Task resetStatusHit;
		
		public GenericPlayer(Point point, float width, float height, BodyType type, World world, float friction,final boolean initialDirection) {
			super(new Vector2(point.x, point.y), width, height, type, world, friction);
			this.currentStatus = Status.IDLE;
			this.currentDirection = initialDirection;
			this.getBody().setUserData(this);
			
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
			return currentDirection;
		}
			
		public void setCurrentDirection(final boolean currentDirection) {
			this.currentDirection = currentDirection;
		}
			
		public void setStatus(final Status currentStatus, final boolean currentDirection) {
			this.currentStatus = currentStatus;
			this.currentDirection = currentDirection;
		}
		
		public void setHit(float damage, boolean direction) {
			this.damage += damage;
			if (resetStatusHit.isScheduled()) {
				resetStatusHit.cancel();
			}
			setCurrentStatus(Status.HIT);
			Timer.schedule(resetStatusHit, 0.3f+this.damage/100);
			this.getBody().setLinearVelocity(direction? 25+damage : -(25+damage), 60f);
		}

}
