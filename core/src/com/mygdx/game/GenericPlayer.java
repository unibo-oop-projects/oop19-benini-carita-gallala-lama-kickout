package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class GenericPlayer extends Actor{
	
	private Status currentStatus;
	private boolean currentDirection; //TRUE Destra FALSE sinistra
	private GenericController controller;
	private Body body;
	
	public GenericPlayer(GenericController controller, Body body, final boolean initialDirection) {
		this.controller = controller;
		this.body = body;
		this.setCurrentStatus(Status.IDLE);
		this.setCurrentDirection(initialDirection);
	}
	
	public Status getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(Status currentStatus) {
		this.currentStatus = currentStatus;
	}
	
	public boolean getCurrentDirection() {
		return currentDirection;
	}

	public void setCurrentDirection(boolean currentDirection) {
		this.currentDirection = currentDirection;
	}

	@Override
	public void act(float delta) {
		this.controller.movements();
		//ci sta qui richiamare la funzione di davide che gestisce le animazioni
		super.act(delta);
	}
	

}
