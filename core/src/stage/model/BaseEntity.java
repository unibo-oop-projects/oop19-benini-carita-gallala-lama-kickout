package stage.model;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;

public class BaseEntity implements Entity {

    private float width;
    private float height;
    protected Body body;

    public BaseEntity(Vector2 point, float width, float height, BodyType type,World world) {
        this.width = width / 2;
        this.height = height / 2;
        
        BodyDef inf = new BodyDef();
        inf.type = type;
        inf.position.set(point.x, point.y);
        inf.fixedRotation = true;
        inf.bullet = true;
        
        this.body = world.createBody(inf);
        PolygonShape shape = new PolygonShape(); 
        shape.setAsBox(this.width, this.height);
        FixtureDef fd = new FixtureDef();
        fd.shape = shape;
        fd.density = 1;
        fd.friction = 0;
        fd.restitution = 0f;
        this.body.createFixture(fd);
        
        shape.dispose();
    }

	@Override
	public Vector2 getPosition() {
		return this.body.getPosition().cpy();
	}

	@Override
	public float getWidth() {
		return this.width;
	}

	@Override
	public float getHeight() {
		return this.height;
	}

	@Override
	public Body getBody() {
		return this.body;
	}
    
}
