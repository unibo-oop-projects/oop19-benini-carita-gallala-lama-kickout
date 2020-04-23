package stage.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import stage.model.BaseTrap;
import stage.model.Trap;

import java.awt.Point;

public class TrapView {

	private Texture imagetrap;
	
	private Trap model;
	private Vector2 point;
	
	public TrapView() {
		this.imagetrap = new Texture("trap.png");
		this.point = new Vector2();
	}
	
	public void setModel(Trap model) {
		this.model = model;
		point = this.model.getPosition();
	}
	
	public void drawTrap(SpriteBatch batch) {
		if(this.model.isSet()) {
			Vector2 bl = new Vector2(point);
			bl.sub(this.model.getWidth()/2, this.model.getHeight()/2);
			batch.draw(this.imagetrap, bl.x, bl.y, this.model.getWidth(), this.model.getHeight());
		}
	}
}
