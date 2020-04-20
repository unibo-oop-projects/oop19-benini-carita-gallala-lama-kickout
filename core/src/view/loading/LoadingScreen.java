package view.loading;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.*;
import java.awt.Point;

import controller.menu.ImageSelector;
import model.menu.Assets;
import utility.AnimationGenerator;
import view.menu.MapGUI;
import view.menu.MenuScreen;
import view.menu.PlayerGUI;


public class LoadingScreen implements Screen {

    private SpriteBatch batch;
    private Stage stage;
    private Table table;
    private Image title;
    private Sprite background;
    private float elapsedTime;
    private AnimationGenerator animationbars;
    private String animationfolder = "Loading_images";
    private MenuScreen nextScreen;

    private final Game mainscreen;

    private PlayerGUI player1;
    private ImageSelector managerpl1;
    private Assets playersassets;

    private PlayerGUI player2;
    private ImageSelector managerpl2;
    private MapGUI map;
    private ImageSelector managermap;
    private Assets mapassets;
    private final Point animationposition;

    public LoadingScreen(Game mainscreen) {
        this.animationposition = new Point(125, 0);
        this.mainscreen = mainscreen;

        this.playersassets = new Assets("PlayerImage");

        player1 = new PlayerGUI();
        this.managerpl1 = new ImageSelector(player1,this.playersassets);

        player2 = new PlayerGUI();
        this.managerpl2 = new ImageSelector(player2,this.playersassets);

        this.mapassets = new Assets("Map_images");
        map = new MapGUI();
        this.managermap = new ImageSelector(map,this.mapassets);

        this.nextScreen = new MenuScreen(mainscreen,this.player1,this.player2,this.map);
    }
    
    @Override
    public void show() {
        this.batch = new SpriteBatch();
        this.stage = new Stage(new ScreenViewport());
        this.table = new Table();

        //elements of screen
        this.background = new Sprite(new Texture("Loading_Background.jpg"));
        this.background.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.title = new Image(new Texture("Logo.png"));
        this.animationbars = new AnimationGenerator(this.animationfolder);

        //position of the elements
        this.table.setFillParent(true);
        this.table.add(title).center();
        this.stage.addActor(table);
    }

    @Override
    public void render(float delta) {
        this.elapsedTime += Gdx.graphics.getDeltaTime();

        Gdx.gl.glClear(GL20.GL_COLOR_CLEAR_VALUE);
        this.batch.begin();
        this.background.draw(this.batch);
        this.batch.draw(this.animationbars.getLoadingbar().getKeyFrame(this.elapsedTime, true), 
                        this.animationposition.x, this.animationposition.y);
        this.batch.end();
        this.stage.draw();

        if (this.isTimeToMenusScreen()) {
            this.mainscreen.setScreen(this.nextScreen);
        }
    }
    
    @Override
    public void resize(int width, int height) {
    }
    
    @Override
    public void dispose() {
        this.batch.dispose();
        this.stage.dispose();
    }
    
    @Override
    public void pause() {
    }
    
    @Override
    public void resume() {
    }
    
    @Override
    public void hide() {
        this.dispose();
    }
    
    //check if the animation of loading bar is finished
    private boolean isTimeToMenusScreen() {
        if (this.animationbars.getLoadingbar().isAnimationFinished(this.elapsedTime)) {
            return true;
        }
        return false;
    }
}
