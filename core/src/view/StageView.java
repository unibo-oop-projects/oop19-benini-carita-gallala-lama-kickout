package view;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.physics.box2d.*;

import view.stage.FighterView;
import view.stage.TrapView;

public class StageView implements Screen {
	
	private World world;
	private Box2DDebugRenderer debugRenderer;
	private OrthographicCamera camera;
 
	private SpriteBatch batch;
	private float elapsedTime;
	private Texture platformImage;
	private Texture platformImage2;
	//ho fatto diviso 5 serve per le proporzioni
	private static final int PPM = 5;
	//deve essere cambiato assolutamente, forse metto una matrice oppure la metto nel model 
	
	private Sprite background;
	
	private FighterView playersView;
	private TrapView trapview;

	public StageView(World world, OrthographicCamera camera, FighterView playersView, TrapView trapview,Sprite background) {
		this.world = world;
		this.camera = camera;
		this.playersView = playersView;
		this.trapview = trapview;
		this.batch = new SpriteBatch();
		this.background = background;
	}

	public void show() {
		this.platformImage2 = new Texture("1200px-SSBU-Battlefield.png");
		//TODO creare un controllo cosi che i due player non possano avere gli stessi comandi, idea: una una mappa o un set
		//il debug andrà tolto
		debugRenderer = new Box2DDebugRenderer();
		
	}

	public void render(float delta) {
		
		//this.playersView.update(this.camera, this.batch);
    	this.elapsedTime += Gdx.graphics.getDeltaTime();
    	world.step(1/60f, 8, 3);
    	Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    	this.batch.begin();
    	this.drawBackground();
    	this.batch.draw(this.platformImage2, camera.viewportWidth/2-(camera.viewportWidth/4)-20,(camera.viewportHeight/2)-25-38,camera.viewportWidth-20, 70);
    	this.trapview.drawTrap(batch);
    	this.playersView.drawPlayers(this.batch, this.elapsedTime);
		this.batch.end();
		if(this.playersView.isAnyoneOut(camera)) {
		    //this.maingame.setScreen(menu);
		    System.out.println("sei fuori");
		}
    	debugRenderer.render(world, camera.combined); 
	}
	public void resize(int width, int height) {
    	batch.setProjectionMatrix(camera.combined);	
    	//se davide sceglie il secondo draw non c'è bisogno della riga sottostante
    	this.background.setSize(Gdx.graphics.getWidth()/PPM, Gdx.graphics.getWidth()/PPM);
    	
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
