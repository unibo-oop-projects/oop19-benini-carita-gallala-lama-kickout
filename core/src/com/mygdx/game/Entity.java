package com.mygdx.game;


import java.awt.Point;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;

public class Entity extends Image {

	protected boolean leftFacing,lastFacing;
	float worldToSceneRatio;
	protected float imgScale;

	private Body body;

	
	
	public Entity(String internalPath,Point point,World world,BodyType type, float worldToScene,float imgScale,Type entityType) {
		//prende l'immagine dal path e la setta come immagine utilizzando il costruttore
		super(new Texture(internalPath));
		//sembra non serva a nulla, ho provato a toglierlo e non è cambiato nulla
		setFacingSide(false);
		//setta le proporzione dell'immagine
		this.imgScale = imgScale;
		this.setScale(imgScale);
		
		this.worldToSceneRatio = worldToScene;
		//mette l'entità nella finestra
		this.setPosition((point.x*worldToScene)-(this.getWidth()*imgScale/2), (point.y*worldToScene)-(this.getHeight()*imgScale/2));
		//richiama la funzione subito sotto
		createBody(point, world, type, entityType);
	}
	//il personaggio è praticamente tutto in questa funzione, anche il pavinto nel caso in cui si scelga
	private void createBody(Point point, World world, BodyType type,Type entityType) {
		//istanzio un tipo bodydef, fa parte della libreria libgdx
		BodyDef bodyDef = new BodyDef();
		//definisco che tipo di corpo sarà
		bodyDef.type = type;
		bodyDef.position.set(point.x,point.y);		
		//do altre caratteristiche al body
	    FixtureDef fixtureDef = new FixtureDef();
	    fixtureDef.density = 100f;
    	fixtureDef.friction = 0f;
    	fixtureDef.restitution= 0.001f;
    	//faccio una forma per il body
    	PolygonShape shape = new PolygonShape();
		shape.setAsBox(
				this.getWidth()/(2*worldToSceneRatio)*imgScale,
				this.getHeight()/(2*worldToSceneRatio)*imgScale
				);
		//do la forma a fixtureDef
		fixtureDef.shape = shape;
		//creo il body nel mondo che sto usando dando le caratteristiche prima definite
	    Body body = world.createBody(bodyDef);
	    //creo il fixture utilizzando le caratteristi di prima
	    Fixture fixture = body.createFixture(fixtureDef);
	    //setto il tipo di corpo che sarà fixture
        fixture.setUserData(entityType);
        //rilascio il corpo
        shape.dispose();
        //setto il corpo creato dal mondo e setto il mio
		this.body = body;
		//non so cosa faccia qui per il momento
		body.setUserData(this);
	}

	public Body getBody() {
		return body;
	}
	
	public void setFacingSide(boolean lookLeft) {
		leftFacing = lookLeft;
	}
	//fa in modo che l'immagine segua il rettangolo e lo renderizzi quindi man mano
	//giusto per fartelo sapere è qui che un leftfacing, sappi che puoi comunque togliere setfacingside
	//si basa tutto sul body praticamente, il setposition mette l'immagine dove si trova il body
	@Override
	public void act(float delta) {
		super.act(delta);
		Body b = this.getBody();
		if(leftFacing != lastFacing) {
			this.setScaleX(imgScale * ((leftFacing)? -1 : 1));
			lastFacing = leftFacing;
		}
		this.setPosition(
				(b.getPosition().x*this.worldToSceneRatio)-1*((leftFacing)? -1 : 1)*(this.getWidth()*this.imgScale/2),
				(b.getPosition().y*this.worldToSceneRatio)-1*(this.getHeight()*this.imgScale/2)
				);
	}
	//il tipo di body sarà non è scelto grazie a questo ma gli dice lui attraverso bodytype
	public enum Type{
		SCENE,ENEMY,PLAYER
	}
}
