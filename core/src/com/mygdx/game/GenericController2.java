package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class GenericController2 implements InputProcessor{
	
	private int left;
	private int right;
	private int jump;
	private Body body;


	public GenericController2(Body body,int left, int right, int jump) {
		this.body =  body;
		this.left = left;
		this.right = right;
		this.jump = jump;
	}

	@Override
	public boolean keyDown(int keycode) {
		System.out.println("ciao");
		if(Gdx.input.isKeyPressed(this.left)) {
			
			body.setLinearVelocity(-(10*3), body.getLinearVelocity().y);
			
		}

		
		
		
		
		/*
		if(Gdx.input.isKeyPressed(this.left)) {
			body.setLinearVelocity(-(10*3), body.getLinearVelocity().y);
			
		}
		*/
		if(Gdx.input.isKeyPressed(this.right)) {
            
            body.setLinearVelocity(10*10, body.getLinearVelocity().y);
            //body.applyLinearImpulse(new Vector2(3000000,0), player.getPosition(),true);
            //player.setLinearVelocity(new Vector2(10f,0f));
            
        }
		
        if(Gdx.input.isKeyJustPressed(this.jump)) {
    		//System.out.println("c");
            //player.applyForceToCenter(0, 9000000, false);
            //player.applyLinearImpulse(new Vector2(0.0f, 3000000), player.getPosition(),true);
            //b.applyLinearImpulse(new Vector2(0,xSpeed*1000),b.getPosition() , true);
            //body.setLinearVelocity(0, 10*10);
        	//body.applyForceToCenter(0, 9000000, false);
        	body.applyLinearImpulse(new Vector2(0.0f, 900000*10), body.getPosition(),true);
        	
        }
        
        
   
      
	
	
	//il corpo che deve avere alla fine
	/*public void movements(){
	 * 
	 * 		
	 * switch (keytyped) {
		case this.left:
				if  quello premuto fai
			
			break;

		default:
			break;
		}

	 * 
	 * }
	 * 
	 */
		return false;
	}

	@Override
	public boolean keyUp(int keycode) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean keyTyped(char character) {
		// TODO Auto-generated method stub
		return false;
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
