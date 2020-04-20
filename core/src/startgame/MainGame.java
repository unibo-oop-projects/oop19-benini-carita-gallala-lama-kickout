package startgame;

import com.badlogic.gdx.*;

import view.loading.LoadingScreen;

public class MainGame extends Game {

    private LoadingScreen loadingscreen;
    
    @Override
    public void create() {
        this.loadingscreen = new LoadingScreen(this);
        setScreen(this.loadingscreen);
    }
}
