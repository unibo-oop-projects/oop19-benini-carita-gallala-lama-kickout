package com.mygdx.game;

public class ControllerTrap {
	private Trappola trapmodel;
	private TrapView view;
	public ControllerTrap(Trappola trapmodel,TrapView view) {
		this.trapmodel = trapmodel;
		this.view = view;
		this.view.setModel(this.trapmodel);
	}

}
