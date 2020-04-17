package com.mygdx.game;


import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import java.awt.Point;

public class Entity extends Image {

	protected boolean leftFacing,lastFacing;
	float worldToSceneRatio;
	protected float imgScale;

	private Body body;

	
	
	public Entity(String internalPath,Point point,World world,BodyType type, float worldToScene,float imgScale,Type entityType) {
		super(new Texture(internalPath));
		setFacingSide(false);
		//setta le proporzione dell'immagine
		this.imgScale = imgScale;
		this.setScale(imgScale);
		
		this.worldToSceneRatio = worldToScene;
		//mette l'entità nella finestra
		this.setPosition((point.x*worldToScene)-(this.getWidth()*imgScale/2), (point.y*worldToScene)-(this.getHeight()*imgScale/2));

		createBody(point, world, type, entityType);
	}
	//il personaggio è praticamente tutto in questa funzione, anche il pavinto nel caso in cui si scelga
	private void createBody(Point point, World world, BodyType type,Type entityType) {
		BodyDef bodyDef = new BodyDef();
		bodyDef.type = type;
		bodyDef.position.set(point.x,point.y);	
		//creo una forma con particolari proprietà fisiche, viene aggregata in un corpo
	    FixtureDef fixtureDef = new FixtureDef();
	    fixtureDef.density = 100f;
    	fixtureDef.friction = 0f;
    	fixtureDef.restitution= 0.001f;
    	PolygonShape shape = new PolygonShape();
		shape.setAsBox(
				this.getWidth()/(2*worldToSceneRatio)*imgScale,
				this.getHeight()/(2*worldToSceneRatio)*imgScale
				);
		fixtureDef.shape = shape;
		//un corpo viene istanziato dentro a un mondo
	    Body body = world.createBody(bodyDef);
	    //istanzio la forma creata sopra
	    body.createFixture(fixtureDef);
	    
        
		this.body = body;
		//inserisco un riferimento alla entity tra i dati di Body
		body.setUserData(this);
		shape.dispose();
	}

	public Body getBody() {
		return body;
	}
	
	public void setFacingSide(boolean lookLeft) {
		leftFacing = lookLeft;
	}
	//fa in modo che l'immagine segua il Body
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

	
	public enum Type{
		SCENE,ENEMY,PLAYER
	}
}
