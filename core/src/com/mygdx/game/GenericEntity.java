package com.mygdx.game;

import java.awt.Point;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

public abstract class GenericEntity{
	
	private float width;
	private float height;
	private Body body;
	private BodyType type;
	private Point position;
	private float friction;
	
	public GenericEntity(Point point, float width, float height, BodyType type, World world, float friction) {
		
		//divide by 2 because libgdx multiple for 2 
		this.width = width/2;
		this.height = height/2;
		this.type = type;
		this.position = point;
		this.friction = friction;
		createBox(world);
	}
	
	private void createBox(World world) {
		//set information of the body
		BodyDef inf = new BodyDef();
		inf.type = this.type;
		inf.position.set(this.position.x, this.position.y);
		inf.fixedRotation = true;
		inf.bullet = true;
		//create the effective body 
		this.body = world.createBody(inf);
		//create a shape 
		PolygonShape shape = new PolygonShape(); 	
		shape.setAsBox(this.width, this.height);
		
		FixtureDef fd = new FixtureDef();
	    fd.shape = shape;
	    fd.density = 1;
	    fd.friction = this.friction;
	    fd.restitution = 0f;
	    this.body.createFixture(fd);
	    
		shape.dispose();
	}
	
	//la uso quando devo attaccare l'immagine al corpo
	public Body getBody() {
		return this.body;
	}

	public Point getPosition() {
		Vector2 v2 = new Vector2(this.getBody().getPosition());
		this.position = new Point((int) v2.x, (int)v2.y);
		return position;
	}
}
