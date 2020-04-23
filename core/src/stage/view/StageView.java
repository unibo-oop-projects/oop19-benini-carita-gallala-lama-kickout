package stage.view;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.physics.box2d.*;

import menu.view.EndingScreen;
import stage.controller.StageController;
import stage.model.Fighter;

public class StageView implements Screen {

	private OrthographicCamera camera;
 
	private SpriteBatch batch;
	//ho fatto diviso 5 serve per le proporzioni
	public static final int PPM = 5;
	//deve essere cambiato assolutamente, forse metto una matrice oppure la metto nel model 
	
	private Sprite background;

	private PlatformsView platformsView;
	private FighterView playersView;
	private TrapView trapsView;
	private Game maingame;

	private StageController controller;

	public StageView(Sprite background,Game game) {
		this.camera = new OrthographicCamera();
		camera.setToOrtho(false, Gdx.graphics.getWidth() / PPM, Gdx.graphics.getHeight() / PPM);
		this.playersView = new FighterView();
		this.trapsView = new TrapView();
		this.platformsView = new PlatformsView();
		
		this.batch = new SpriteBatch();
		this.background = background;
		this.maingame = game;
		new Box2DDebugRenderer();
	}

	public void show() {
		
	}

	public void render(float delta) {

		controller.update();
		this.playersView.update(this.camera, this.batch);
    	
    	Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    	this.batch.begin();
    	this.drawBackground();
    	this.platformsView.draw(batch);
    	this.trapsView.draw(batch);
    	this.playersView.draw(batch);
		this.batch.end();
		controller.debug(camera.combined);
	}
	
	public void resize(int width, int height) {
    	batch.setProjectionMatrix(camera.combined);	
    	this.background.setSize(Gdx.graphics.getDisplayMode().width / PPM,
                Gdx.graphics.getDisplayMode().width / PPM);
    }
	
	@Override
	public void pause() {
	}
	@Override
	public void resume() {	
	}
	@Override
	public void hide() {	
	}
    @Override
    public void dispose() {
    }

    public float getWidth() {
    	return this.camera.viewportWidth;
    }
    
    public float getHeight() {
    	return this.camera.viewportHeight;
    }
    
    public void setController(StageController controller) {
    	this.controller = controller;
    }
    
    public void setEndingScreen(Fighter loser) {
    	this.maingame.setScreen(new EndingScreen(this.maingame,loser.getNamePlayer()));
    }
    
	public PlatformsView getPlatformsView() {
		return platformsView;
	}

	public FighterView getPlayersView() {
		return playersView;
	}

	public TrapView getTrapsView() {
		return trapsView;
	}

    private void drawBackground() {
    	this.background.setCenter(camera.viewportWidth/2, camera.viewportHeight/2);
    	this.background.draw(batch);
    }
 
}
