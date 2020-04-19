package com.mygdx.game;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;
import com.badlogic.gdx.physics.box2d.World;
import java.awt.Point;

public class Trappola extends GenericEntity{

	private boolean status;
	private Timer.Task restart;
	private Timer.Task duration;
	private Body body;
	private float width;
	private float height;
	public Trappola(Point point, float width, float height, BodyType type, World world, float friction) {
		super(new Vector2(point.x, point.y), width, height, type, world, friction);
		this.width = width;
		this.height = height;
		this.newFixiture();
		this.getBody().setUserData(this);
		this.status = false;
		restart = new Task() {
			
			public void run() {
				status = true;
					
			}
		};
		Timer.schedule(restart, 5f);
		
		duration = new Task() {
			
			
			public void run() {
				body.setGravityScale(1);
				
			}
		};
	}
	
	private void newFixiture() {
		this.getBody().getFixtureList().first().setSensor(true);
	}

	public boolean getStatus() {
		return this.status;
	}

	public void setStatus(boolean status) {
		Timer.schedule(restart, 5f);
		this.status = status;
	}
	
	public void trap1(Body body) {
		
		//questa trappola aumenta la gravita del giocare per 3 secondi poi dopo la rimette come prima
		if(this.status) {
			this.body = body;
			//body.setAwake(false);
			this.body.setGravityScale(2);
			Timer.schedule(duration, 3f);
			this.setStatus(false);
		}
		
	}

	public float getWidth() {
		return this.width;
	}

	public float getHeight() {
		return this.height;
	}
	

}
