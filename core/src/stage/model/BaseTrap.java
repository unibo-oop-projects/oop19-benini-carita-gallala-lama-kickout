package stage.model;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;
import com.badlogic.gdx.physics.box2d.World;

public class BaseTrap extends BaseEntity implements Trap{

	private boolean isSet;
	private Timer.Task clear;
	private Task set;
	private Body target;
	
	public BaseTrap(Vector2 point, float width, float height, BodyType type, World world) {
		super(point, width, height, type, world);
		body.setUserData(this);
		this.newFixiture();
		
		this.isSet = false;
		
		set = new Task() {
			
			@Override
			public void run() {
				isSet = true;
			}
			
		};
		
		clear = new Task() {

			public void run() {
				target.setGravityScale(1);
			}
		};
		
		Timer.schedule(set, 0);
	}
	
	public boolean isSet() {
		return this.isSet;
	}
	
	public void trigger(Fighter p) {
		if(this.isSet) {
			p.getBody().setGravityScale(2);
			Timer.schedule(clear, 3f);
			this.isSet = false;
			this.target = p.getBody();
			Timer.schedule(set, 10f);
		}	
	}

	private void newFixiture() {
		body.getFixtureList().first().setSensor(true);
	}

}
