package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import java.awt.Point;

public class GenericEntity {
	
	private int width;
	private int height;
	private Body body;
	private BodyType type;
	private Point point;
	
	public GenericEntity(Point point, int width, int height, BodyType type,World world) {
		
		//divide by 2 because libgdx multiple for 2 
		this.width = width;
		this.height = height;
		this.type = type;
		this.point = point;
		
		createBox(world);
		
	}
	
	private void createBox(World world) {
		//set information of the body
		BodyDef inf = new BodyDef();
		inf.type = this.type;
		inf.position.set(this.point.x, this.point.y);
		inf.fixedRotation = true;
		//create the effective body 
		this.body = world.createBody(inf);
		//create a shape 
		PolygonShape shape = new PolygonShape(); 	
		shape.setAsBox(this.width, this.height);
		//add the shape to body
		this.body.createFixture(shape, 1.0f);
		//delete the shape
		shape.dispose();

		
	}
	
	//la uso quando devo attaccare l'immagine al corpo
	public Body getBody() {
		return this.body;
	}
	
}
