package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class GenericPlayer extends Actor{
	
	private GenericController controller;
	private Body body;
	
	
	public GenericPlayer(GenericController controller, Body body) {
		this.controller = controller;
		this.body = body;
		
	}


	@Override
	public void act(float delta) {
		//System.out.println(body.getPosition());
		
		this.controller.movements();
		//ci sta qui richiamare la funzione di davide che gestisce le animazioni
		super.act(delta);
	}
	

}
