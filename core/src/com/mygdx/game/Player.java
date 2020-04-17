package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.utils.TimeUtils;


import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;
import java.awt.Point;

public class Player extends Entity {

	boolean attacking;
	private boolean moveLeft, moveRight;
	boolean inputDisabled;	
	//utilizzato per decidere quanto si sposta o dura ogni azione. Usato in jumping, hurt e attacking
	long startTime;
	private boolean hurt;
	private boolean jumping;
	
	public Player(Point point, World world, float worldToScene, float imgScale) {
		//chiama il costruttore di entity e crea il corpo per il personaggio
		super("male/Idle (1).png", point, world, BodyType.DynamicBody, worldToScene, imgScale, Type.PLAYER);
		//prende il body appena creato
		Body b = this.getBody();
		//dice che il corpo de essere sempre corrispondente all'immagine e non deve fare come vuole
		b.setFixedRotation(true);
	}
	//non so se sia utilizzato da qualcuno, da chiedere a luca
	public boolean isAttacking() {
		return attacking;
	}
	//se il tasto è premuto dice che devi muoversi
	public boolean tryMoveLeft() {
		if(!inputDisabled) {
			moveLeft = true;
			setFacingSide(true);
		}
		return moveLeft;
	}
	//se il tasto è premuto dice che devi muoversi
	public boolean tryMoveRight() {
		if(!inputDisabled) {
			moveRight = true;
			setFacingSide(false);
		}
		return moveRight;
	}
	//se il tasto è rilasciato dice che devi fermarsi
	public void voidMoveLeft() {
		this.moveLeft = false;
	}
	//se il tasto è rilasciato dice che devi fermarsi
	public void voidMoveRight() {
		this.moveRight = false;
	}
	//quando premi il tasto corrispondente all'attacco lui entra nello stato di attacco per un certo tempo
	public boolean tryAttack() {
		if(!inputDisabled && !attacking) {
			startTime = TimeUtils.millis();
			attacking = true;
			inputDisabled = true;
		}
		return attacking;
	}
	
	public boolean tryJump() {
		if(!inputDisabled && !jumping) {
			jumping = true;
			inputDisabled = true;
			this.startTime = TimeUtils.millis();
		}
		return jumping;
	}
	// se viene attaccato entra nello stato hurt per un certo tempo
	public void setHurt() {
		if(!hurt) {
			hurt = true;
			attacking = false;
			inputDisabled = true;
			startTime = TimeUtils.millis();
		}
	}

	@Override
	public void act(float delta) {
		super.act(delta);
		logic();
	}
	//cuore di questa classe. Vengono gestiti i movimenti
	private void logic() {
		Body b = getBody();
		//vede se è stato attaccato
		if(hurt) {
			b.setLinearVelocity(new Vector2(leftFacing? 10 : -10, 10));
			if(TimeUtils.timeSinceMillis(startTime) > 200) {
				hurt = false;
				inputDisabled = false;
			}
		}else if(attacking) {
			float xSpeed = 20f;
			xSpeed*= (leftFacing)? -1 : 1;
			b.setLinearVelocity(xSpeed,0f);
			if(TimeUtils.timeSinceMillis(startTime) > 100) {
				attacking = false;
				inputDisabled = false;
			}
			
		}else if(jumping){
			//vede se sta saltando
			float xSpeed = 30f;
			//b.setLinearVelocity(0,xSpeed);
			b.applyLinearImpulse(new Vector2(0,xSpeed*1000),b.getPosition() , true);
			if(TimeUtils.timeSinceMillis(startTime) > 20 ) {
				jumping = false;
				inputDisabled = false;
			}
		}else{
			//controlla il movimento verso destra o sinistra
			if(moveRight && !moveLeft) {
				b.setLinearVelocity(new Vector2(4f,0f));
			}else if(moveLeft && !moveRight) {
				b.setLinearVelocity(new Vector2(-4f,0f));
			}else {
				b.setLinearVelocity(new Vector2(0,0));
			}
		}
	}
}
