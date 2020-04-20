package model;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;

public abstract class Entity {

    private float width;
    private float height;
    private Body body;
    private BodyType type;
    private Vector2 point;
    private float friction;

    public Entity(Vector2 point, float width, float height, BodyType type,World world,float friction) {
        //divide by 2 because libgdx multiple for 2 
        this.width = width / 2;
        this.height = height / 2;
        this.type = type;
        this.point = point;
        this.friction = friction;
        createBox(world);
    }

    private void createBox(World world) {
        //set information of the body
        BodyDef inf = new BodyDef();
        inf.type = this.type;
        inf.position.set(this.point.x, this.point.y);
        inf.fixedRotation = true;
        inf.bullet = true;
        //create the effective body 
        this.body = world.createBody(inf);
        //create a shape 
        PolygonShape shape = new PolygonShape(); 
        shape.setAsBox(this.width, this.height);
        //add the shape to body
        FixtureDef fd = new FixtureDef();
        fd.shape = shape;
        fd.density = 1;
        fd.friction = this.friction;
        fd.restitution = 0f;
        this.body.createFixture(fd);
        //delete the shape
        shape.dispose();
    }

    //la uso quando devo attaccare l'immagine al corpo
    public Body getBody() {
        return this.body;
    }
    
    public boolean isOut(OrthographicCamera camera) {
        return false;
    }
}
