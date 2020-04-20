package controller;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;

import model.Attack;
import model.Fighter;
import model.Platform;
import model.Status;
import model.Trap;
import view.StageView;


public class CollisionHandler implements ContactListener{

	
	public CollisionHandler(StageView view) {
		view.setContactListener(this);
	}

    @Override
    public void beginContact(Contact contact) {
    	Object o1 = contact.getFixtureA().getBody().getUserData();
    	Object o2 = contact.getFixtureB().getBody().getUserData();

        if (o1 instanceof Trap && o2 instanceof Fighter || o2 instanceof Trap && o1 instanceof Fighter) {
            if (o1 instanceof Trap) {
                Trap temp = (Trap) o1;
                temp.trap1(((Fighter) o2).getBody());
            } else {
                Trap temp = (Trap) o2;
                temp.trap1(((Fighter) o1).getBody());
            }
        }
        
        if ((o1 instanceof Fighter && o2 instanceof Attack)  || (o1 instanceof Attack && o2 instanceof Fighter)) {
        	Vector2 fpos;
        	Vector2 apos;
        	Fighter f;
        	Attack a;
            if (o1 instanceof Attack) {
            	a = (Attack) o1;
            	f = (Fighter) o2;
            } else {
            	a = (Attack) o2;
            	f = (Fighter) o1;
            }
        	fpos = f.getBody().getPosition();
        	apos = a.getBody().getPosition();
        	Vector2 direction = new Vector2((fpos.x - apos.x),(fpos.y - apos.y)).nor();
        	a.trigger(f, direction);
        }
    }

	@Override
	public void endContact(Contact contact) {
		
	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {
		
	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {
		
		
		
	}

}
