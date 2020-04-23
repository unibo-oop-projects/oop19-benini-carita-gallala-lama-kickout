package stage.model;

import com.badlogic.gdx.math.Vector2;

public interface Fighter extends Entity{
	
    public Status getCurrentStatus();

    public void setCurrentStatus(final Status currentStatus);

    public Direction getCurrentDirection();

    public void setCurrentDirection(final Direction currentDirection);

    public void setHit(float damage, Vector2 direction);

    public String getFolderName();

	public String getNamePlayer();
 
	public enum Status {
		
		IDLE("idle"),
		WALK("walk"),
		JUMP("jump"),
		HIT("hit"),
		ATTACK1("attack1");
			
		public String getString() {
			return string;
		}
			
		private final String string;
		private Status(String string) {
			this.string=string;
				
		}
	};

	public enum Direction {

		LEFT,
		RIGHT;
	}
}
