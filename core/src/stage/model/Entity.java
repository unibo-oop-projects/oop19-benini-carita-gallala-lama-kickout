package stage.model;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public interface Entity {
	
	public Vector2 getPosition();
	
	public Body getBody();
	
	public float getWidth();
	
	public float getHeight();
}
