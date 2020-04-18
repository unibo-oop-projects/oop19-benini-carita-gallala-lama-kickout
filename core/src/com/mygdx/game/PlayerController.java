package com.mygdx.game;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;


/**
 * maps actual keys to the character controls*/
public class PlayerController extends InputListener {
	
	//è una classe creata da lui sul momento con un costruttore nuovo vuoto
	public class KeyMapping {
		//questi valori sono settati da lui in ThekickOutGame manualmente, per quello sono pubblici
		//una cosa sbagliata dopo l'altra 
		public int leftKey;
		public int rightKey;
		public int upKey;
		public int downKey;
		public int aKey;
		public int bKey;
		public int xKey;
		public int yKey;
		
		public KeyMapping() {
		}
	}

	private final Player player;
	private KeyMapping mapping;

	PlayerController(Player player, KeyMapping map) {
		this.player = player;
		//utilizzato per nulla, se lo togli un cambia assolutamente nulla
		this.setMapping(map);
	}
	
	@Override
	public boolean keyDown(InputEvent event, int keycode) {
		System.out.println(mapping.aKey+" "+keycode);
		if(keycode == mapping.bKey) {
			System.out.println("sto accando");
			//player.tryAttack();
		}
		if(keycode == mapping.aKey) {
			System.out.println("sono dentro "+keycode);
			//player.tryJump();
		}
		//quando il tasto va giu lui setta vero il movimento e quindi lui si muove, appena alzi il tasto richiama
		//keyup e la funzione corrispondente che mette a false il movimento
		if(keycode == mapping.rightKey) {
			//player.tryMoveRight();
		}
		if(keycode == mapping.leftKey) {
			//player.tryMoveLeft();
		}
		
		return true;	
	}
	
	public boolean keyUp(InputEvent event, int keycode) {
		
		if(keycode == mapping.rightKey) {
			//player.voidMoveRight();
		}
		if(keycode == mapping.leftKey) {
			//player.voidMoveLeft();
		}
		return true;	
	}
	
	//anche questo non serve a nulla, è qui per il gusto del cazzo
	public KeyMapping getMapping() {

		return mapping;
	}

	public void setMapping(KeyMapping mapping) {
		this.mapping = mapping;
	}
}