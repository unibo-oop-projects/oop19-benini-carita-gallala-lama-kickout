package com.mygdx.game;

import com.badlogic.gdx.*;

public class MainGame extends Game{
	
	private LoadingScreen loadingscreen;
	
	public void create() {
		this.loadingscreen = new LoadingScreen(this);
		setScreen(this.loadingscreen);
		//setScreen(new MenuScreen());
	}
}
