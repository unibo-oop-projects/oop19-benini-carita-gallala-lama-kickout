package com.mygdx.game.desktop;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import com.mygdx.game.MainGame;
import com.mygdx.game.PartenzaProvvisoria;
import com.mygdx.game.PlayMap;


public class DesktopLauncher {
	public static void main (String[] arg) {
		LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();

		//config.height = 600;
		//config.width = 1200;
		//new LwjglApplication(new PlayMap(), config);
		//new LwjglApplication(new MyGdxGame(), config);
		new LwjglApplication(new MainGame(), config);
		//new LwjglApplication(new PartenzaProvvisoria(), config);
	}
}
