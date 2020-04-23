package  stage.controller;
import com.badlogic.gdx.physics.box2d.*;

import stage.model.Fighter;
import stage.model.Trap;
import stage.model.Attack;
import stage.view.StageView;


public class CollisionHandler implements ContactListener{

    @Override
    public void beginContact(Contact contact) {
    	Object o1 = contact.getFixtureA().getBody().getUserData();
    	Object o2 = contact.getFixtureB().getBody().getUserData();

        if (o1 instanceof Trap && o2 instanceof Fighter || o2 instanceof Trap && o1 instanceof Fighter) {
            if (o1 instanceof Trap) {
                Trap temp = (Trap) o1;
                temp.trigger((Fighter) o2);
            } else {
                Trap temp = (Trap) o2;
                temp.trigger((Fighter) o1);
            }
        }
        
        if ((o1 instanceof Fighter && o2 instanceof Attack)  || (o1 instanceof Attack && o2 instanceof Fighter)) {
        	Fighter f;
        	Attack a;
            if (o1 instanceof Attack) {
            	a = (Attack) o1;
            	f = (Fighter) o2;
            } else {
            	a = (Attack) o2;
            	f = (Fighter) o1;
            }
        	a.trigger(f);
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