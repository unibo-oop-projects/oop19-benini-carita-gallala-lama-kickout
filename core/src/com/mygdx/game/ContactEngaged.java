package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Manifold;

public class ContactEngaged implements ContactListener {
	
	private GenericEntity pl1;
	private GenericEntity pl2;
	//questa classe NON FARLA VEDERE agli altri e chiedila di fare a luca dato che è un suo compito.
	//se Ramzi ti dimentichi il motivo, è semplice, luca puo ancora sorprenderti 
	@Override
	public void beginContact(Contact contact) {
		this.pl1 = (GenericEntity)contact.getFixtureA().getUserData();
		this.pl2 = (GenericEntity)contact.getFixtureB().getUserData();
		if(!this.isStaticCollision(contact.getFixtureA().getBody().getType(), contact.getFixtureB().getBody().getType())) {
			
			//System.out.println("inizio pl1 "+this.pl2.getBody().getLinearVelocity()+"pl2 "+this.pl1.getBody().getLinearVelocity());
			
			//this.pl1.getBody().setLinearVelocity(-this.pl2.getBody().getLinearVelocity().x,0);
			
			if(this.pl1.getBody().getLinearVelocity().isZero()) {
				this.pl2.getBody().setLinearVelocity(0, 0);
			}
			if(this.pl2.getBody().getLinearVelocity().isZero()) {
				this.pl1.getBody().setLinearVelocity(0, 0);
			}
		}
		
	}

	@Override
	public void endContact(Contact contact) {
		// TODO Auto-generated method stub
		System.out.println("fine contatto");
		
	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {
		
		
		// TODO Auto-generated method stub
		if(!this.isStaticCollision(contact.getFixtureA().getBody().getType(), contact.getFixtureB().getBody().getType())) {
			
			//mi guardo in maniera polleg chi dei due sta attaccando
			System.out.println(oldManifold.getLocalPoint());
			if(this.pl1.ramzi == 2) {
				System.out.println("il pl2 è stato colpito");
				//qui mettere la repulsione
				//la cosa da implementare un po' difficile è che la repulsione deve essere opposta al giocatore
			}
			if(this.pl2.ramzi == 2) {
				//setto una repulsione a p1
				System.out.println("il pl1 è stato colpito");
				//qui mettere la repulsione
				//la cosa da implementare un po' difficile è che la repulsione deve essere opposta al giocatore
				//lo farai se luca non lo fa altrimenti chiedi a davide e matte. Dovresti metterci poco, ricordati ramzi che 
				//per farlo bello deve esserci il richiamo applyforce oppure velocity e il valore gli e lo passa il richiamo 
				//di una funzione a cui passi il corpo che attacca, in questo modo ne vede la posizione e capisce che valore tornare.
				//Ramzi non hai pensato altro, non sai nemmeno ancora come usare la repulsione. probabilmente quello che hai pensato è
				//sbagliato è c'è un modo più figo con libgdx, continua a studiare sta libreria e forse ti verrà una idea.
				//Nel caso sappi che va bene anche una funzione schifosa che lo calcola. RICORDA CHE SEI IN UN GRUPPO, chiedi aiuto. 
			}
			
		
		}
		
	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {
		// TODO Auto-generated method stub
	}
	
	private boolean isStaticCollision(BodyType pl1, BodyType pl2) {
		if(pl1.equals(BodyType.StaticBody) || pl2.equals(BodyType.StaticBody)) {
			return true;
		}
			
		return false;
	}

}
