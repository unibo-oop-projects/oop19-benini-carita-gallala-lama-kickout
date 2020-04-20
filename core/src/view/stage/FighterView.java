package view.stage;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.*;
import java.awt.Point;

import model.Fighter;
import utility.Pair;

import java.util.LinkedList;

public class FighterView {

    private InputMultiplexer multiplexer;
    private LinkedList<Pair<Fighter, AnimationManager>> players;
    private AnimationManager ramzi;

    private float elapsedTime2 = 0;

    private static final int PPM = 5;
    
    public FighterView(String player1, String player2) {
        System.out.println(player1);
        this.multiplexer = new InputMultiplexer();
        this.players = new LinkedList<>();
        this.ramzi = new AnimationManager(player1);
        
        Gdx.input.setInputProcessor(multiplexer);
    }

    public void drawPlayers(SpriteBatch batch, float elapsedTime) {
        
        for (Pair<Fighter, AnimationManager> player : this.players) {
            this.elapsedTime2 += Gdx.graphics.getDeltaTime() / 1.5f;
            /*
            batch.draw(this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime2,true),
                    player.getBody().getPosition().x-5, player.getBody().getPosition().y-7,
                    5f, 0f,
                    this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime2,true).getRegionWidth()*0.3f, 
                    this.ramzi.getAnimation(player.getCurrentStatus()).getKeyFrame(elapsedTime2,true).getRegionHeight()*0.35f,
                    (player.getCurrentDirection() ? 1 : -1), 1, 0);*/
            batch.draw(player.getY().getAnimation((player.getX()).getCurrentStatus()).getKeyFrame(elapsedTime2,true),
                    player.getX().getBody().getPosition().x-5, player.getX().getBody().getPosition().y-10,
                    5f, 0f,
                    player.getY().getAnimation((player.getX()).getCurrentStatus()).getKeyFrame(elapsedTime2,true).getRegionWidth()*0.3f,
                    player.getY().getAnimation((player.getX()).getCurrentStatus()).getKeyFrame(elapsedTime2,true).getRegionHeight()*0.35f,
                    (player.getX().getCurrentDirection() ? 1 : -1), 1, 0);
        }
        
        
    }

	public void setElapsedTime2(float elapsedTime2) {
		this.elapsedTime2 = elapsedTime2;
	}

	public void setListener(InputProcessor listener) {
    	this.multiplexer.addProcessor(listener);
    }
    public void setBodyPlayer(Fighter body) {
        this.players.add(new Pair<Fighter, AnimationManager>(body , new AnimationManager(body.getName())));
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
		for (Pair<Fighter, AnimationManager> player : players) {
			temp = Math.max(maxw, this.getEffetivePosition(player.getX().getBody().getPosition(), effetivewidth, effetiveheight,camera).x);
			temp2 = Math.max(maxh, this.getEffetivePosition(player.getX().getBody().getPosition(), effetivewidth, effetiveheight,camera).y);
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
	
	public boolean isAnyoneOut(OrthographicCamera camera) {
	    for (Pair<Fighter, AnimationManager> fighter : players) {
            if(fighter.getX().isOut(camera)) {
                return true;
            }
        }
	    return false;
	}

}
