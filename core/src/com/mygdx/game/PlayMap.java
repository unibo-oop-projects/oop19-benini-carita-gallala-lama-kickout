package com.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import java.awt.Point;

public class PlayMap extends ApplicationAdapter {
	//in gioco le classi Genericcontroller,genericplayer e generic entity
	private World world;
	private Box2DDebugRenderer debugRenderer;
	private OrthographicCamera camera;
	Stage stage;
	Stage stage2;
	
	private GenericPlayer playermanager;
	private GenericEntity player;
	private GenericController playercontr;
	private GenericPlayer player2manager;
	private GenericEntity player2;
	private GenericController playercontr2;
	
	private GenericEntity platform;
	


    @Override
    public void create () {
    	//TODO creare un controllo cosi che i due player non possano avere gli stessi comandi, idea: una una mappa o un set
    	stage =  new Stage(new ScreenViewport());
    	
    	camera = new OrthographicCamera();
		camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		//TODO renderla una costastante
		float gravity = (float) -(9.8*10);
		world = new World(new Vector2(0,gravity), false);
		
		debugRenderer = new Box2DDebugRenderer();
		
		platform = new GenericEntity(new Point(Gdx.graphics.getWidth()/2,Gdx.graphics.getHeight()/4),Gdx.graphics.getWidth()/4, 50, BodyType.StaticBody, world);
		
		player = new GenericEntity(new Point(Gdx.graphics.getWidth()/2-150,Gdx.graphics.getHeight()/4+100),50, 50, BodyType.DynamicBody, world);
		playercontr = new GenericController(player.getBody(), Keys.Q, Keys.D, Keys.SPACE);
		playermanager = new GenericPlayer(playercontr,player.getBody());
		
		player2 = new GenericEntity(new Point(Gdx.graphics.getWidth()/2,Gdx.graphics.getHeight()/4+100),50, 50, BodyType.DynamicBody, world);
		playercontr2 = new GenericController(player2.getBody(), Keys.LEFT, Keys.RIGHT, Keys.UP);
		player2manager = new GenericPlayer(playercontr2,player2.getBody());
		
		
		
    }

    @Override
    public void render() {
    	Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    	world.step(1 / 30f, 8, 3);
    	
    	playermanager.act(Gdx.graphics.getDeltaTime());
    	player2manager.act(Gdx.graphics.getDeltaTime());
    
    	debugRenderer.render(world, camera.combined);

    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void dispose() {

    }

}
