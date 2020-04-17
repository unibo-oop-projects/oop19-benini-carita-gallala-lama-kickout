package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.utils.TimeUtils;

import java.text.DecimalFormat;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;
import com.brashmonkey.spriter.Point;

public class Player extends Entity {

	boolean attacking;
	private boolean moveLeft, moveRight;
	boolean inputDisabled;	
	//utilizzato per decidere quanto si sposta o dura ogni azione. Usato in jumping, hurt e attacking
	long startTime;
	private boolean hurt;
	private boolean jumping;
	
	public Player(Point point, World world, float worldToScene, float imgScale) {
		super("male/Idle (1).png", point, world, BodyType.DynamicBody, worldToScene, imgScale, Type.PLAYER);
		Body b = this.getBody();
		//previene la rotazione del corpo
		b.setFixedRotation(true);
	}

	
	public boolean isAttacking() {
		return attacking;
	}
	//se non è impossibilitato,muove a sinistra
	public boolean tryMoveLeft() {
		if(!inputDisabled) {
			moveLeft = true;
			setFacingSide(true);
		}
		return moveLeft;
	}
	//se non è impossibilitato,muove a destra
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
	
	//entra nello stato di attacco per un certo tempo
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
	
	//cuore di questa classe. Viene gestita la risposta del player allo stato interno
	private void logic() {
		Body b = getBody();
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
			float xSpeed = 30f;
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
