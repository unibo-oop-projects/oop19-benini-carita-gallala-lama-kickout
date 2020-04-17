package com.mygdx.game;

import java.awt.Point;
import com.mygdx.game.PlayerController.KeyMapping;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class TheKickOutGame extends ApplicationAdapter {
	//TODO nel caso rimanga tempo aggiustare il fatto che puoi portare il giocatore fuori spingendo
	
	private Stage stage;
	private World world;

	private float worldToSceneRatio = 64;

	private Player player1;
	private Player player2;
	
	private PlayerController ctr;
	private KeyMapping controller1;
	private PlayerController ctr2;
	private KeyMapping controller2;

	
	
	private OrthographicCamera camera;
	private Box2DDebugRenderer debugRenderer;
	@Override
	public void create () {
		
		camera = new OrthographicCamera();
		camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		
		stage = new Stage(new ScreenViewport());
		world = new World(new Vector2(0,-100), true);

		

		player1 = new Player(new Point(1, 10),world,worldToSceneRatio,0.5f);	

		ctr = new PlayerController(player1, null);

		controller1 = ctr.new KeyMapping();
		controller1.leftKey = Input.Keys.A;
		controller1.rightKey = Input.Keys.D;
		controller1.aKey = Input.Keys.SPACE;
		controller1.bKey = Input.Keys.B;

		ctr.setMapping(controller1);

		
	
		player2 = new Player(new Point(10, 10),world,worldToSceneRatio,0.5f);	
		ctr2 = new PlayerController(player2, null);
		controller2 = ctr2.new KeyMapping();
		controller2.leftKey = Input.Keys.J;
		controller2.rightKey = Input.Keys.L;
		controller2.aKey = Input.Keys.ENTER;
		controller2.bKey = Input.Keys.CONTROL_RIGHT;
		ctr2.setMapping(controller2);
			
		GenericEntity platform = new GenericEntity(new Point(Gdx.graphics.getWidth()/2,Gdx.graphics.getHeight()/4),Gdx.graphics.getWidth()/2, 50, BodyType.StaticBody, world);

		stage.addListener(ctr);
		stage.addActor(player1);	
		
		stage.addListener(ctr2);
		stage.addActor(player2);
		
		Gdx.input.setInputProcessor(stage);
		
		debugRenderer =  new Box2DDebugRenderer();
	}

	@Override
	public void render () {
		
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		stage.act();
		stage.draw();
		debugRenderer.render(world, stage.getCamera().combined);
		
		world.step(1/60f, 6, 2);	
	}
	
	@Override
	public void dispose () {
		world.dispose();
		stage.dispose();
	
	}
	
	@Override
	public void resize(int width, int height) {
		stage.getViewport().update(width, height, true);
	}
}
