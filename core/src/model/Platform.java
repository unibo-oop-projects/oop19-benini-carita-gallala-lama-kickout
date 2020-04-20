package model;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import java.awt.Point;

public class Platform extends Entity {

    private float width;
    private float height;
    private Point point;

    public Platform(Point point, float width, float height, BodyType type, World world, float friction) {
        super(new Vector2(point.x, point.y), width, height, type, world, friction);
        this.getBody().setUserData(this);
        this.width = width;
        this.height = height;
        this.point = new Point((int)(point.x - (width / 2)),(int)( point.y - (height / 2)));
    }

    public float getWidth() {
        return this.width;
    }
    
    public float getHeight() {
        return this.height;
    }
    
    public Point getPoint() {
        return this.point;
    }
}
