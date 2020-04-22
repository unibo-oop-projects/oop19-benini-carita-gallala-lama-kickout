package stage.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import stage.model.Platform;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class PlatformsView {

	private Map<Platform, ViewData> platforms;
	public PlatformsView() {
		this.platforms = new HashMap<>();
	}
	
    public void drawPlatforms(SpriteBatch batch) {
        for (Entry<Platform, ViewData> plat : this.platforms.entrySet()) {
        	Platform p = plat.getKey();
        	Vector2 pos = p.getBody().getPosition();
        	ViewData v = plat.getValue();
        	int left = (int) (pos.x - v.width/2 + v.offset.x);
        	int bottom = (int) (pos.y - v.height/2 + v.offset.y);
        	batch.draw( v.image, left, bottom, v.width, v.height);
        }
    }

	public void add(Platform p, Texture t, Vector2 offsetFromPlatform, float imgWidth, float imgHeight) {
		this.platforms.put( p, new ViewData(t, imgWidth, imgHeight, offsetFromPlatform));
	}
	
	
	private class ViewData{
		public Texture image;
		public float width;
		public float height;
		public Vector2 offset;
		
		public ViewData(final Texture image, final float width, final float height, final Vector2 offsetFromBody){
			this.image = image;
			this.width = width;
			this.height = height;
			this.offset = offsetFromBody;
		}
		
	}
            
}
