package stage.model;

import com.badlogic.gdx.math.Vector2;

public class StageBounds{
	
	private Vector2 origin;
	private float width;
	private float height;
	
	
	public StageBounds(Vector2 origin, float width, float height) {
		this.origin = origin;
		this.width = width;
		this.height = height;
	}
	
	public boolean isOut(Vector2 vector2) {
		float minX = origin.x - width/2;
		float maxX = origin.x + width/2;
		float minY = origin.y - height/2;
		float maxY = origin.y + height/2;
		return (vector2.x < minX || vector2.x > maxX || vector2.y < minY || vector2.y > maxY);
		
	}
}