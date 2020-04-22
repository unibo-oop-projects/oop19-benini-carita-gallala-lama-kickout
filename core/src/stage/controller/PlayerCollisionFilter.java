package stage.controller;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.ContactFilter;
import com.badlogic.gdx.physics.box2d.Fixture;

import stage.model.Fighter;
import stage.model.Status;


/**[TOCHECK]</br>
 * ContactFilter dedicato ai giocatori,permette la loro intersezione
 * 
 * */
public class PlayerCollisionFilter implements ContactFilter {

	@Override
	public boolean shouldCollide(Fixture fixtureA, Fixture fixtureB) {
		Body b1 = fixtureA.getBody();
		Body b2 = fixtureB.getBody();
		if(b1.getUserData() instanceof Fighter && b2.getUserData() instanceof Fighter) {
				return false;
		}else{
			return true;
		}
	}

}