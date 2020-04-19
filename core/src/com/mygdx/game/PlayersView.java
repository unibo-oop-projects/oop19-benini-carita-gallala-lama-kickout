package com.mygdx.game;

import java.util.LinkedList;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.*;
import java.awt.Point;

public class PlayersView {
	
	private InputMultiplexer multiplexer;
	private LinkedList<GenericPlayer> players;
	private AnimationManager ramzi;
	
	private float elapsedTime2 = 0;

	private static final int PPM = 5;
	public PlayersView(String player1, String player2) {
		System.out.println(player1);
		this.multiplexer = new InputMultiplexer();
		this.players = new LinkedList<GenericPlayer>();
		this.ramzi = new AnimationManager(player1);
		
		Gdx.input.setInputProcessor(multiplexer);
		
		
	}
	
	public void drawPlayers(SpriteBatch batch, float elapsedTime) {
		
		for (GenericPlayer player : this.players) {
    		/*batch.draw(this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime,true),
        			player.getBody().getPosition().x-5, player.getBody().getPosition().y-10,
                    5f, 0f, 10f, 20f,
                    (player.getCurrentDirection() ? 1 : -1), 1, 0);	*/
			this.elapsedTime2+=Gdx.graphics.getDeltaTime()/1.5;

			batch.draw(this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime2,true),
        			player.getBody().getPosition().x-5, player.getBody().getPosition().y-7,
                    5f, 0f,
                    this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime2,true).getRegionWidth()*0.3f, 
    				this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime2,true).getRegionHeight()*0.35f,
                    (player.getCurrentDirection() ? 1 : -1), 1, 0);
			

			/*
			
    		batch.draw(this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime,true), 
    				player.getBody().getPosition().x-12, player.getBody().getPosition().y-10,
    				this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime,true).getRegionWidth()*0.3f, 
    				this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime,true).getRegionHeight()*0.35f);
    		*/
		}
	}
	
	public void setElapsedTime2(float elapsedTime2) {
		this.elapsedTime2 = elapsedTime2;
	}

	public void setListener(InputProcessor listener) {
    	this.multiplexer.addProcessor(listener);
    }
    public void setBodyPlayer(GenericPlayer body) {
    	this.players.add(body);
    }
    
    public void update(OrthographicCamera camera,SpriteBatch batch) {
    	
    	float effetivewidth = (camera.viewportWidth*camera.zoom)/2;
    	float effetiveheight = (camera.viewportHeight*camera.zoom)/2;
    	
    	Point position = this.getMaxXY(effetivewidth, effetiveheight,camera);
    	
    	if(effetivewidth-position.x<25 ) {
    		camera.zoom += 0.01;	
    	}
    	if(effetivewidth-position.x>60 ) {
    		camera.zoom -= 0.005;	
    	}
    	if(effetiveheight-position.y<35) {
    		camera.zoom += 0.02;
    	}
    	
    	camera.zoom = MathUtils.clamp(camera.zoom, 1f, (Gdx.graphics.getWidth()/PPM)/camera.viewportWidth);
    	
    	camera.update();
    	batch.setProjectionMatrix(camera.combined);
    }
	private Point getMaxXY(float effetivewidth,float effetiveheight, OrthographicCamera camera) {
		float maxw = 0;
    	float temp = 0;
    	float temp2 = 0;
    	float maxh = 0;
		for (GenericPlayer player : players) {
			temp = Math.max(maxw, this.getEffetivePosition(player.getBody().getPosition(), effetivewidth, effetiveheight,camera).x);
			temp2 = Math.max(maxh, this.getEffetivePosition(player.getBody().getPosition(), effetivewidth, effetiveheight,camera).y);
			if(temp!=maxw) {
				maxw = temp;
			}
			if(temp2!=maxh) {
				maxh = temp2;
			}
		} 
		return new Point(maxw, maxh);
	}
	
	private Point getEffetivePosition(Vector2 position, float width, float height,OrthographicCamera camera) {
		Point temp = new Point();
		temp.x = Math.abs(position.x - ((camera.viewportWidth*(1-camera.zoom))/2)-width);		
		temp.y = Math.abs(position.y - ((camera.viewportHeight*(1-camera.zoom))/2)-height);
		
		return temp;
	}

}
