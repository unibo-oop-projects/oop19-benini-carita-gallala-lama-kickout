package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Manifold;

public class ContactEngaged implements ContactListener {
	
	private GenericEntity entity1;
	private GenericEntity entity2;
	
	@Override
	public void beginContact(Contact contact) {
		
		this.entity1 = (GenericEntity)contact.getFixtureA().getBody().getUserData();
		this.entity2 = (GenericEntity)contact.getFixtureB().getBody().getUserData();
		
		if ((entity1 instanceof Player && entity2 instanceof Attack) ||
			(entity1 instanceof Attack && entity2 instanceof Player)) {
			if (entity1 instanceof Attack) {
				((Attack)entity1).trigger((Player) entity2);
			} else {
				((Attack)entity2).trigger((Player) entity1);
			}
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