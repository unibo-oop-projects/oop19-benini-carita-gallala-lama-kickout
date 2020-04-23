package stage.view;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.*;

import stage.model.Fighter.Direction;
import stage.model.Fighter;
import stage.model.StageBounds;

import java.awt.Point;
import java.util.LinkedList;
import java.util.Optional;

import utility.Pair;

public class FighterView {

    private InputMultiplexer multiplexer;
    private LinkedList<Pair<Fighter, AnimationManager>> players;

    private float elapsedTime;

    private static final int PPM = 5;
    
    public FighterView() {

        this.multiplexer = new InputMultiplexer();
        this.players = new LinkedList<>();
        this.elapsedTime = 0;
        
        Gdx.input.setInputProcessor(multiplexer);
    }

    public void drawPlayers(SpriteBatch batch) {
        
        for (Pair<Fighter, AnimationManager> player : this.players) {
            this.elapsedTime += Gdx.graphics.getDeltaTime() / 1.5f;

            batch.draw(player.getY().getAnimation((player.getX()).getCurrentStatus()).getKeyFrame(elapsedTime,true),
                    player.getX().getBody().getPosition().x-5, player.getX().getBody().getPosition().y-7,
                    5f, 0f,
                    player.getY().getAnimation((player.getX()).getCurrentStatus()).getKeyFrame(elapsedTime,true).getRegionWidth()*0.3f,
                    player.getY().getAnimation((player.getX()).getCurrentStatus()).getKeyFrame(elapsedTime,true).getRegionHeight()*0.35f,
                    (player.getX().getCurrentDirection().equals(Direction.RIGHT) ? 1 : -1), 1, 0);
        }
        
        
    }

	public void setElapsedTime(float elapsedTime) {
		this.elapsedTime = elapsedTime;
	}

	public void setListener(InputProcessor listener) {
    	this.multiplexer.addProcessor(listener);
    }
	
    public void setBodyPlayer(Fighter body) {
        this.players.add(new Pair<Fighter, AnimationManager>(body , new AnimationManager(body.getFolderName())));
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
    	
    	camera.zoom = MathUtils.clamp(camera.zoom, 1f,
                (Gdx.graphics.getDisplayMode().width / PPM) / camera.viewportWidth);
    	
    	camera.update();
    	batch.setProjectionMatrix(camera.combined);
    }

	private Point getMaxXY(float effetivewidth,float effetiveheight, OrthographicCamera camera) {
		int maxw = 0;
    	int temp = 0;
    	int temp2 = 0;
    	int maxh = 0;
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
		temp.x = (int) Math.abs(position.x - ((camera.viewportWidth*(1-camera.zoom))/2)-width);		
		temp.y = (int) Math.abs(position.y - ((camera.viewportHeight*(1-camera.zoom))/2)-height);
		return temp;
	}
	
	public Optional<Fighter> isAnyoneOut(StageBounds bounds) {
	    for (Pair<Fighter, AnimationManager> fighter : players) {
            if(bounds.isOut(fighter.getX().getPosition())) {
                return Optional.ofNullable(fighter.getX());
            }
        }
	    return Optional.empty();
	}
}
