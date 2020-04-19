package com.mygdx.game;


	public enum Status {
		
		IDLE("idle"),
		WALK("walk"),
		JUMP("jump"),
		HIT("hit"),
		ATTACK("attack");
		
		public String getString() {
			return string;
		}
		
		private final String string;
		private Status(String string) {
			this.string=string;
			
		}
	};

