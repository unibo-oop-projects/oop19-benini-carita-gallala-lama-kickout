package com.mygdx.game;


import java.awt.Point;
import java.util.Optional;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.*;



public class LoadingScreen implements Screen{
	
	private SpriteBatch batch;
	private Stage stage;
	private Table table;
	private Image title;
	private Sprite background;
	private float elapsedTime;
	private AnimationManaged animation_bars;
	private String animation_folder = "Loading_images";
	//private MenuScreen nextScreen;
	
	private final Game mainscreen;
	
	private long start_loading_time;
	private long attual_loading_time;
	/*
	private PlayerGUI player1;
	private GenericSwitchImages managerpl1;
	private GenericAssets playersassets;
	
	private PlayerGUI player2;
	private GenericSwitchImages managerpl2;
	private MapGUI map;
	private GenericSwitchImages managermap;
	private GenericAssets mapassets;
	*/
	private final Point animationposition;

	public LoadingScreen(Game mainscreen) {
		
		this.animationposition = new Point(125, 0);
		
		this.mainscreen = mainscreen;
		/*
		this.playersassets = new GenericAssets("Map_images");
		
		player1 = new PlayerGUI();
		this.managerpl1 = new GenericSwitchImages(player1,this.playersassets);
	
		player2 = new PlayerGUI();
		this.managerpl2 = new GenericSwitchImages(player2,this.playersassets);
		
		this.mapassets = new GenericAssets("Map_images");
		map = new MapGUI();
		this.managermap = new GenericSwitchImages(map,this.mapassets);
		
		this.nextScreen = new MenuScreen(mainscreen,this.player1,this.player2,this.map);
		//this.nextScreen = nextscreen;
		*/
	}
	
	public void show() {
		
		this.batch = new SpriteBatch();
		this.stage = new Stage(new ScreenViewport());
		this.table = new Table();
		
		//elements of screen
		this.background = new Sprite(new Texture("Loading_Background.jpg"));
		this.background.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		this.title = new Image(new Texture("Logo.png"));
		this.animation_bars = new AnimationManaged(this.animation_folder);
		
		//position of the elements
		this.table.setFillParent(true);
		this.table.add(title).center();
		this.stage.addActor(table);
		//for the check of loading bar animation in the method isTimeToMenusScreen()
		start_loading_time = System.currentTimeMillis();
	}

	public void render(float delta) {
		this.elapsedTime += Gdx.graphics.getDeltaTime();
		
		Gdx.gl.glClear(GL20.GL_COLOR_CLEAR_VALUE);
		this.batch.begin();
		this.background.draw(this.batch);
		this.batch.draw(this.animation_bars.getLoadingbar().getKeyFrame(this.elapsedTime, true), 
						this.animationposition.x, this.animationposition.y);
		this.batch.end();
		this.stage.draw();
		
		if(this.isTimeToMenusScreen()) {
			//this.mainscreen.setScreen(new MenuScreen(this.mainscreen));
			//this.mainscreen.setScreen(this.nextScreen);
		}
		
	}

	public void resize(int width, int height) {
	}
	public void dispose() {
		this.batch.dispose();
		this.stage.dispose();
	}
	public void pause() {
	}
	public void resume() {
	}
	public void hide() {
		this.dispose();
	}
	//check if the animation of loading bar is finished
	private boolean isTimeToMenusScreen() {
		attual_loading_time = System.currentTimeMillis();
		
		if(this.attual_loading_time - this.start_loading_time > this.animation_bars.getAnimationDuration()) {
			return true;
		}
		return false;
	}
	
}
