package com.mygdx.game;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.*;

import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;

public class MenuScreen implements Screen{
	private final Game mainscreen;
	private Stage stage;
	private Skin skin;
	private Table table;

	private PlayerGUI player1;
	private PlayerGUI player2;
	private MapGUI map;
	private TextButton playbutton;
	private final float buttondistance = 10;
	
	private SpriteBatch batch;
	
	private Dialog dialog;
	private Stage stagedialog;
	
	private InputMultiplexer inputMultiplexer;
	
	public MenuScreen(Game mainscreen, PlayerGUI player1, PlayerGUI player2, MapGUI map) {
		this.mainscreen = mainscreen;
		this.player1 = player1;
		this.player2 = player2;
		this.map = map;
	}

	public void show() {
		inputMultiplexer = new InputMultiplexer();

		
		batch = new SpriteBatch();
		
		stage = new Stage();
		stagedialog = new Stage(new ScreenViewport());
		skin = new Skin(Gdx.files.internal("Skin/comic-ui.json"));
		table = new Table();
		table.setFillParent(true);
		
		
		
		playbutton = new TextButton("PLAY NOW!!",skin);
		
		dialog = new Dialog("", skin);
		dialog.text("Enter name of players!!").setColor(Color.BLACK);
		dialog.button("OK");

/*
		//objects for first player
		tableplayer = new Table();
		//tableplayer.setFillParent(true);
		tableplayer2 = new Table();
		//tableplayer2.setFillParent(true);
		
		firstplayer = new Label("Inserisci nome:", skin);
		player = new Label("Scegli personaggio", skin);
		firstplayertext = new TextField("", skin);
		playerimage = new Image(new Texture("Loading_Background.jpg"));
		arrowimage = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-3.png")));
		arrowimage1 = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-2.png")));
		playbutton = new TextButton("PLAY NOW!!",skin);

		//sector for player one
		tableplayer2.add(playerimage);
		tableplayer.add(firstplayer);
		tableplayer.add();
		tableplayer.add();
		tableplayer.add(player);
		tableplayer.row();
		tableplayer.add(firstplayertext);
		tableplayer.add().expandX();
		tableplayer.add(arrowimage).size(75);
		tableplayer.add(tableplayer2).size(150, 75);
		tableplayer.add(arrowimage1).size(75);
*/		
		
		//tableplayer.setDebug(true);
		//table.setDebug(true);
		//tableplayer.setDebug(true);
		//table.add(tableplayer).prefSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

		//position of every element in the window
		table.add(player1.GUI()).prefSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		table.row();
		table.add(player2.GUI()).prefSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		table.row();
		table.add(map.GUI()).prefSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		table.row();
		table.add(playbutton).padBottom(this.buttondistance);
		stage.addActor(table);
		
		//Gdx.input.setInputProcessor(stage);
		
		inputMultiplexer.addProcessor(stagedialog);
		inputMultiplexer.addProcessor(stage);
		Gdx.input.setInputProcessor(inputMultiplexer);
	}
	
	public void render(float delta) {
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		//Gdx.gl.glClearColor(this.getValueColorConverted(6),this.getValueColorConverted(34), this.getValueColorConverted(52), 1);
		this.batch.begin();
		//background
		this.map.getSelected().draw(this.batch);
		this.batch.end();
		//draw all the buttons and text fields
		stage.act();
		stage.draw();
		//draw the dialog if it is set the method dialog.show
		stagedialog.act();
		stagedialog.draw();
			
		//check for the change of the screen
		if(playbutton.isPressed()) {
			if(isAllSet()) {
				//this.mainscreen.setScreen(new PlayMap(new InformationForMap(this.player1.getPlayertext(), this.player2.getPlayertext(), this.player1.getSelected(), this.player2.getSelected(), this.map.getSelected())));	
				new PartenzaProvvisoria(this.mainscreen,
				new InformationForMap(this.player1.getPlayertext(), this.player2.getPlayertext(), this.player1.getIndexselected(), this.player2.getIndexselected(), this.map.getSelected()));
			}else {
				dialog.show(stagedialog);
			}
		}
		
		
	}

	public void resize(int width, int height) {
		stage.getViewport().setScreenSize(width, height);
		stagedialog.getViewport().setScreenSize(width, height);
		batch.getProjectionMatrix().setToOrtho2D(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
	}

	public void pause() {	
		
	}
	

	public void resume() {	
	}
	
	public void hide() {
		this.dispose();
	}
	
	public void dispose() {
		this.stage.dispose();
		this.stagedialog.dispose();
		this.batch.dispose();
		this.skin.dispose();
		
	}
	//check if there are two players name
	private boolean isAllSet() {
		if(this.player1.getPlayertext().isEmpty() || this.player2.getPlayertext().isEmpty()) {
			return false;
		}
		return true;
	}
/*
	//method used because the library manages colors diffently
	private float getValueColorConverted(float value) {
		return (value/255);
	}
*/	
}
