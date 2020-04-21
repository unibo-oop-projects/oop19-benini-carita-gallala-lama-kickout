package view;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import view.loading.LoadingScreen;

public class EndingScreen implements Screen{
    
    private final Game maingame;
    private Skin skin;
    private TextButton menubutton;
    private TextButton exitbutton;
    private Stage stage;
    private Table table;
    private final String winner;
    private Label title;
    
    public EndingScreen(Game maingame, String winner) {
        this.maingame = maingame;
        this.winner = winner;
    }
    
    @Override
    public void show() {
        this.skin = new Skin(Gdx.files.internal("Skin/comic-ui.json"));
        this.menubutton = new TextButton("MENU",skin);
        this.exitbutton = new TextButton("EXIT",skin);
        this.title = new Label("THE LOSER IS " + this.winner, skin, "title");
        this.stage = new Stage(new ScreenViewport());
        this.table = new Table();
        this.table.setFillParent(true);
        
        this.table.add(this.title);
        this.table.row();
        this.table.add(this.menubutton);
        this.table.row();
        this.table.add(this.exitbutton);
        
        this.stage.addActor(this.table);
        Gdx.input.setInputProcessor(this.stage);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act();
        stage.draw();
        if (this.menubutton.isPressed()) {
            this.maingame.setScreen(new LoadingScreen(this.maingame));
        }
        if (this.exitbutton.isPressed()) {
            Gdx.app.exit();
        }
        
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().setScreenSize(width, height);    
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

}
