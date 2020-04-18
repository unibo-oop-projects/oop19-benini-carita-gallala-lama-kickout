package com.mygdx.game;

public enum Status {
	//Gli stati possibili di animazioni che si possono controllare
	IDLE("idle"),
	WALK("walk"),
	JUMP("jump"),
	ATTACK1("attack1");
		
	public String getString() {
		return string;
	}
		
	private final String string;
	private Status(String string) {
		this.string=string;
			
	}
};