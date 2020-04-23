package menu;

import com.badlogic.gdx.Game;

import menu.controller.ImageSelector;
import menu.model.Assets;
import menu.view.MapGUI;
import menu.view.MenuScreen;
import menu.view.PlayerGUI;

public class MenuStarter {

    public MenuStarter(final Game mainScreen) {
    	Assets playersAssets = new Assets("PlayerImage");

        PlayerGUI player1 = new PlayerGUI();
        new ImageSelector(player1, playersAssets);

        PlayerGUI player2 = new PlayerGUI();
        new ImageSelector(player2, playersAssets);

        Assets mapassets = new Assets("Map_images");
        MapGUI map = new MapGUI();
        new ImageSelector(map, mapassets);

        mainScreen.setScreen(new MenuScreen(mainScreen, player1,
                                                 player2, map));
    }
}
