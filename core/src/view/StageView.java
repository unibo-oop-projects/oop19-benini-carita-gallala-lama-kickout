package view;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.physics.box2d.*;

import view.stage.FighterView;
import view.stage.PlatformsView;
import view.stage.TrapView;

public class StageView implements Screen {
	
	private World world;
	private Box2DDebugRenderer debugRenderer;
	private OrthographicCamera camera;
 
	private SpriteBatch batch;
	private Texture platformImage;
	//ho fatto diviso 5 serve per le proporzioni
	private static final int PPM = 5;
	//deve essere cambiato assolutamente, forse metto una matrice oppure la metto nel model 
	
	private Sprite background;
	
	private FighterView playersView;
	private TrapView trapsView;
	private Game maingame;
	private PlatformsView platformsView;

	public StageView(World world, OrthographicCamera camera, FighterView playersView, TrapView trapsView,PlatformsView platformsView, Sprite background,Game game) {
		this.world = world;
		this.camera = camera;
		this.playersView = playersView;
		this.trapsView = trapsView;
		this.platformsView = platformsView;
		
		this.batch = new SpriteBatch();
		this.background = background;
		this.maingame = game;
		this.debugRenderer = new Box2DDebugRenderer();
	}

	public void show() {
		
	}

	public void render(float delta) {

		/*???*/this.playersView.update(this.camera, this.batch);
    	world.step(1/60f, 8, 3);
    	
    	Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    	this.batch.begin();
    	this.drawBackground();
    	this.platformsView.drawPlatforms(batch);
    	this.trapsView.drawTrap(batch);
    	this.playersView.drawPlayers(this.batch);
		this.batch.end();

		debugRenderer.render(world, camera.combined); 
		if(this.playersView.isAnyoneOut(camera).isPresent()) {
		    this.maingame.setScreen(new EndingScreen(this.maingame,this.playersView.isAnyoneOut(camera).get().getNamePlayer()));
		}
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
    
    public void setContactListener(ContactListener listener) {
    	this.world.setContactListener(listener);
    }
    private void drawBackground() {
    	this.background.setCenter(camera.viewportWidth/2, camera.viewportHeight/2);
    	this.background.draw(batch);
    }
}
