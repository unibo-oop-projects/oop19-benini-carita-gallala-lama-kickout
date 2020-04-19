package com.mygdx.game;


public class GenericController2 {
	
	private int left;
	private int right;
	private int jump;
	private int attack;

	private GenericPlayer body;
	private PlayersView view;

	public GenericController2(GenericPlayer body, PlayersView view, int left, int right, int jump,int attack) {
		this.left = left;
		this.right = right;
		this.jump = jump;
		this.attack = attack;
		
		this.body =  body;
		this.view = view;
		this.view.setListener(new MovementListener(this.body, this.left, this.right, this.jump, this.attack,this.view));
		this.view.setBodyPlayer(body);		
	}
}
