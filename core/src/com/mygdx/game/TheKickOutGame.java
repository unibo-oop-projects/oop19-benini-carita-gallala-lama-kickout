package com.mygdx.game;

import com.brashmonkey.spriter.Point;
import com.mygdx.game.Entity.Type;
import com.mygdx.game.PlayerController.KeyMapping;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class TheKickOutGame extends ApplicationAdapter {
	//TODO nel caso rimanga tempo aggiustare il fatto che puoi portare il giocatore fuori spingendo
	SpriteBatch batch;
	Texture img;
	Entity player1;
	Entity[] floorTiles;
	private Stage stage;
	private World world;
	private float worldToSceneRatio = 64;
	Box2DDebugRenderer debugRenderer;
	
	@Override
	public void create () {
		
		//uno stage rappresenta una gerarchia di oggetti che vanno a costituire la parte grafica
		stage = new Stage(new ExtendViewport(2000,1000));	//virtual window size,in world scale
		Gdx.input.setInputProcessor(stage);
		world = new World(new Vector2(0,-100), false);
		//per mostrare le forme di box2d
		debugRenderer = new Box2DDebugRenderer();
		
		//istanzia un giocatore
		final Player player1 = new Player(new Point(1, 10f),world,worldToSceneRatio,0.5f);	
		//crea un controller per il giocatore, è un semplice input listener che ascolta quello che succede 
		PlayerController ctr = new PlayerController(player1, null);
		//prende la classe per settare i tasti che userà
		KeyMapping controller1 = ctr.new KeyMapping();
		controller1.leftKey = Input.Keys.A;
		controller1.rightKey = Input.Keys.D;
		controller1.aKey = Input.Keys.SPACE;
		controller1.bKey = Input.Keys.B;
		
		ctr.setMapping(controller1);

		//aggiunginge i controlli del player1 allo stage,()
		stage.addListener(ctr);
		//aggiunge il player1 allo stage
		stage.addActor(player1);
		
		//crea il giocatore due e fa le stesse cose che ha fatto per il giocatore 1
		final Player player2 = new Player(new Point(10, 10f),world,worldToSceneRatio,0.5f);	
		player2.setDebug(true);
		PlayerController ctr2 = new PlayerController(player2, null);
		KeyMapping controller2 = ctr2.new KeyMapping();
		controller2.leftKey = Input.Keys.J;
		controller2.rightKey = Input.Keys.L;
		controller2.aKey = Input.Keys.ENTER;
		controller2.bKey = Input.Keys.CONTROL_RIGHT;
		ctr2.setMapping(controller2);
		stage.addListener(ctr2);
		stage.addActor(player2);
		
		float floorScale = 1f;
		for(int i=0; i < 30; i++) {
				stage.addActor(new Entity("tileset/Tiles/Tile (2).png",new Point(2*i,5),world,BodyType.StaticBody,worldToSceneRatio,floorScale, Type.SCENE));
		}
	
	}

	@Override
	public void render () {
		//pulizia schermo
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
	
		stage.act();
		stage.draw();
		//uso due scale diverse per la scena grafica e il mondo fisico, quindi ho bisogno di correggere la scala della telecamera di debugRenderer
		Matrix4 a = stage.getCamera().combined.cpy();
		a.scale(64f, 64f, 1f);
		//mostro le sagome dei corpi in sovraimpressione
		debugRenderer.render(world, a);
		//gestisce tutta la fisica che si presenta nel gioco
		world.step(1/30f, 6, 2);
	}
	
	@Override
	public void dispose () {
		batch.dispose();
	}
	
	@Override
	public void resize(int width, int height) {
		stage.getViewport().update(width, height, true);
	}
}
