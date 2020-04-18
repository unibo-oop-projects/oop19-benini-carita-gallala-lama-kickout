package com.mygdx.game;

import java.awt.Point;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class PlayMap extends ApplicationAdapter {
	//in gioco le classi Genericcontroller2 e generic entity
	private World world;
	private Box2DDebugRenderer debugRenderer;
	private OrthographicCamera camera;
	Stage stage;
	Stage stage2;
	

	//private GenericEntity player;
	private Player player;
	private Point player1pos;
	private Player player2;
	private Point player2pos;

	
	private Platform platform;
	private Point platformpos;
	private AnimationManaged animation_bars;
	private String animation_folder = "prova";
	private SpriteBatch batch;
	private float elapsedTime;
	
	private static final int PPM = 4;
	
	
	AnimationManager animationManager;
    @Override
    public void create () {
    	
    	camera = new OrthographicCamera();
		camera.setToOrtho(false, Gdx.graphics.getWidth()/PPM, Gdx.graphics.getHeight()/PPM);
		//TODO renderla una costastante
		float gravity = (float) -(9.8*20);
		world = new World(new Vector2(0,gravity), false);
		
		debugRenderer = new Box2DDebugRenderer();
		debugRenderer.setDrawContacts(true);
		
		this.platformpos = new Point((int)camera.viewportWidth/2,(int)camera.viewportHeight/2-25);
		platform = new Platform(this.platformpos,camera.viewportWidth/2, 12, BodyType.StaticBody, world,0.3f);
		//per il momento vedo se è qui che lui attacca ma piu avanti sarà il controller ha settarlo e poi il contatto a controllarlo 
		
		this.player1pos = new Point(this.platformpos.x,this.platformpos.y+20);
		player = new Player(this.player1pos,10, 20, BodyType.DynamicBody, world,0.2f, true);
		GenericController2 p1 = new GenericController2(player.getBody(), Keys.A, Keys.D, Keys.SPACE,Keys.F);
		
		this.player2pos = new Point(this.platformpos.x+20,this.platformpos.y+20);
		player2 = new Player(this.player2pos,10, 20, BodyType.DynamicBody, world,0.2f, false);
		GenericController2 p2 = new GenericController2(player2.getBody(), Keys.LEFT, Keys.RIGHT, Keys.UP,Keys.M);
		
		batch = new SpriteBatch();
		
	
		this.animationManager = new AnimationManager("prova2");
		
		InputMultiplexer multiplexer = new InputMultiplexer();
		multiplexer.addProcessor(p1);
		multiplexer.addProcessor(p2);
		
		Gdx.input.setInputProcessor(multiplexer);
		
    }

    @Override
    public void render() {
    	this.elapsedTime += Gdx.graphics.getDeltaTime();
    	Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    	world.step(1/60f, 8, 3);
    	this.batch.begin();
    	this.batch.draw(this.animationManager.getAnimation(this.player.getCurrentStatus()).getKeyFrame(elapsedTime),
    					player.getBody().getPosition().x-5, player.getBody().getPosition().y-10,
    					5f, 0f, 10f, 20f,
    					(player.getCurrentDirection() ? 1 : -1), 1, 0);
    	
    	this.batch.draw(this.animationManager.getAnimation(this.player2.getCurrentStatus()).getKeyFrame(elapsedTime),	// Sprite
						player2.getBody().getPosition().x-5, player2.getBody().getPosition().y-10,						// Posizione X, Y
						5f, 0f, 10f, 20f,																				// Larghezza/Lunghezza
						(player2.getCurrentDirection() ? 1 : -1), 1, 0);												// Scala di rotazione
		this.batch.end();
    	debugRenderer.render(world, camera.combined);
    }

    @Override
    public void resize(int width, int height) {
    	//camera.viewportHeight = height/PPM;
    	//camera.viewportWidth = width/PPM;
    	//camera.update();
    	batch.getProjectionMatrix().setToOrtho2D(0, 0, camera.viewportWidth, camera.viewportHeight);

    }

    @Override
    public void dispose() {
    	

    }
    

}
