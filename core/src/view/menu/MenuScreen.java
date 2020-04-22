package view.menu;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.*;

import controller.StageStarter;
import controller.StageBuilder;
import utility.StageData;

public class MenuScreen implements Screen {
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
    
    @Override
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
        //position of every element in the window
        table.add(player1.GUI()).prefSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        table.row();
        table.add(player2.GUI()).prefSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        table.row();
        table.add(map.GUI()).prefSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        table.row();
        table.add(playbutton).padBottom(this.buttondistance);
        stage.addActor(table);

        inputMultiplexer.addProcessor(stagedialog);
        inputMultiplexer.addProcessor(stage);
        Gdx.input.setInputProcessor(inputMultiplexer);
    }
    
    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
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
        if (playbutton.isPressed()) {
            if (isAllSet()) {
                new StageBuilder(
                		this.mainscreen,
                		new StageData(this.player1.getPlayertext(), this.player2.getPlayertext(), this.player1.getIndexselected(), this.player2.getIndexselected(), this.map.getSelected())
                		).buildBasic();
            } else {
                dialog.show(stagedialog);
            }
        }
    }
    
    @Override
    public void resize(int width, int height) {
        stage.getViewport().setScreenSize(width, height);
        stagedialog.getViewport().setScreenSize(width, height);
        batch.getProjectionMatrix().setToOrtho2D(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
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
    
    @Override
    public void dispose() {
        this.stage.dispose();
        this.stagedialog.dispose();
        this.batch.dispose();
        this.skin.dispose();
    }

    //check if there are two players name
    private boolean isAllSet() {
        if (this.player1.getPlayertext().isEmpty() || this.player2.getPlayertext().isEmpty()) {
            return false;
        }
        return true;
    }
}
