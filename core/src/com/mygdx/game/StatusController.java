package com.mygdx.game;

public class StatusController {
	private Status curentStatus;
	private boolean curentDirection; //TRUE Destra FALSE sinistra
	//questa classe consente di gestire le animazioni e permetterà di ribaltarle se il giocatore va al contrario
	public StatusController(final boolean initialDirection) {
		this.setCurentStatus(Status.IDLE);
		this.setCurentDirection(initialDirection);
	}

	public Status getCurentStatus() {
		return curentStatus;
	}

	public void setCurentStatus(Status curentStatus) {
		this.curentStatus = curentStatus;
	}

	public boolean isCurentDirection() {
		return curentDirection;
	}

	public void setCurentDirection(boolean curentDirection) {
		this.curentDirection = curentDirection;
	}
}
