package com.mygdx.game;

import java.util.Optional;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.joints.WeldJointDef;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;

public class GenericController2 implements InputProcessor{
	
	private int left;
	private int right;
	private int jump;
	private int attack;
	private Body body;
	
	Player player;
	
	Timer.Task ciao;
	Timer.Task destroy;

	public GenericController2(Body body,int left, int right, int jump,int attack) {
		this.body =  body;
		this.left = left;
		this.right = right;
		this.jump = jump;
		this.attack = attack;
		player = (Player)body.getUserData();
		
		ciao = new Task() {
			@Override
			public void run() {
				player.setCurrentStatus(Status.IDLE);
			}
		};
	}
	
	private void manageJoint(Body playerBody, Body attackBody) {
		WeldJointDef def = new WeldJointDef();
    	
    	def.collideConnected = false;
    	def.bodyA = playerBody;
    	def.bodyB = attackBody;
    	
    	def.initialize(playerBody, attackBody, playerBody.getPosition());
    	playerBody.getWorld().createJoint(def);
    	
    	
	}
	
	@Override
	public boolean keyDown(int keycode) {
			
		if(keycode == this.attack) {
        	//attacco
        }
        if(keycode == this.left) {
        	body.setLinearVelocity(-90, body.getLinearVelocity().y);
        	player.setCurrentDirection(false);
        }
        if(keycode == this.right) {
        	body.setLinearVelocity(90, body.getLinearVelocity().y);        	
        	player.setCurrentDirection(true);
        }
        
        if(keycode == this.jump) {
            body.setLinearVelocity(body.getLinearVelocity().x, 100);
            player.setCurrentStatus(Status.JUMP);
        	ciao.cancel();
			Timer.schedule(ciao, 1);
        }
	
		return false;
	}

	@Override
	public boolean keyUp(int keycode) {
		if(keycode == this.left || keycode == this.right) {
			body.setLinearVelocity(0, 0);
			//body.setAwake(false);
			//body.setAwake(true);
			player.setCurrentStatus(Status.IDLE);
		}
		
		
		//body.applyLinearImpulse(new Vector2(300, 0), body.getPosition(),true);
		return false;
	}

	@Override
	public boolean keyTyped(char character) {

		return true;
	}

	@Override
	public boolean touchDown(int screenX, int screenY, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchUp(int screenX, int screenY, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchDragged(int screenX, int screenY, int pointer) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mouseMoved(int screenX, int screenY) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean scrolled(int amount) {
		// TODO Auto-generated method stub
		return false;
	}

	
}
