package stage.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import stage.model.Trap;

import java.awt.Point;

public class TrapView {

	private Texture imagetrap;
	
	private Trap model;
	private Point point;
	
	public TrapView() {
		this.imagetrap = new Texture("trap.png");
		this.point = new Point(0, 0);
	}
	
	public void setModel(Trap model) {
		this.model = model;
		this.point = new Point((int)(this.model.getBody().getPosition().x-this.model.getWidth()/2), 
							   (int)(this.model.getBody().getPosition().y-this.model.getHeight()/2));
	}
	
	public void drawTrap(SpriteBatch batch) {
		
		if(this.model.getStatus()) {
			batch.draw(this.imagetrap, this.point.x, this.point.y, this.model.getWidth()+2, this.model.getHeight()+2);
		}
		
	}
}
