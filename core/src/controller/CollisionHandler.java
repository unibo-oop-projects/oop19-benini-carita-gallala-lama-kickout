/*package controller;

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

	public void beginContact(Contact contact) {
		//trappola numero uno, si attiva dopo 5 secondi e ferma il giocatore
		//una volta toccata viene disattivata per 5 secondi poi ritorna attiva
		
        if (contact.getFixtureA().getBody().getUserData() instanceof Trap
        || contact.getFixtureB().getBody().getUserData() instanceof Trap) {
			
			if (contact.getFixtureA().isSensor()) {
				Trap temp = (Trap)contact.getFixtureA().getBody().getUserData();
				temp.trap1(contact.getFixtureB().getBody());
			}else {
				Trap temp = (Trap)contact.getFixtureB().getBody().getUserData();
				temp.trap1(contact.getFixtureA().getBody());
			}
		}
		
		System.out.println("inizio contatto");
		this.playerOnTheGround(contact.getFixtureA().getBody(), contact.getFixtureB().getBody());
		
		if ((contact.getFixtureA().getBody().getUserData() instanceof Fighter && contact.getFixtureB().getBody().getUserData() instanceof Attack) ||
				(contact.getFixtureA().getBody().getUserData() instanceof Attack && contact.getFixtureB().getBody().getUserData() instanceof Fighter)) {
				if (contact.getFixtureA().getBody().getUserData() instanceof Attack) {
					((Attack)contact.getFixtureA().getBody().getUserData()).trigger((Fighter) contact.getFixtureB().getBody().getUserData());
				} else {
					((Attack)contact.getFixtureB().getBody().getUserData()).trigger((Fighter) contact.getFixtureA().getBody().getUserData());
				}
			}
		
	}

	@Override
	public void endContact(Contact contact) {
		
		if(isPlayersCollision(contact.getFixtureA().getBody(), contact.getFixtureB().getBody())) {
			System.out.println("cshvbjhbfd");
			this.checkPlayer((Fighter)contact.getFixtureA().getBody().getUserData());
			this.checkPlayer((Fighter)contact.getFixtureB().getBody().getUserData());	
		}
		System.out.println("fine contatto");
		
	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {
		
	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {
		
		
		
	}
	private boolean isPlayersCollision(Body pl1, Body pl2) {
		if(pl1.getUserData() instanceof Fighter && pl2.getUserData() instanceof Fighter) {
			return true;
		}
		return false;
	}
	
	private boolean isStaticCollision(Body pl1, Body pl2) {
		if((pl1.getUserData() instanceof Platform || pl2.getUserData() instanceof Platform) &&
		   (pl1.getUserData() instanceof Fighter || pl2.getUserData() instanceof Fighter)) {
			return true;
		}	
		return false;
	}
	
	private void playerOnTheGround(Body pl1, Body pl2) {
		Fighter player ;
		if(isStaticCollision(pl1, pl2)) {
			System.out.println("sono qui");
			if(pl1.getType().equals(BodyType.StaticBody) ) {
				player = (Fighter) pl2.getUserData();
			}else {
				player = (Fighter) pl1.getUserData();
			}
			if(player.getCurrentStatus().equals(Status.JUMP)) {
				player.setCurrentStatus(Status.IDLE);
			}
			this.checkPlayer(player);
		}
		
	}
	
	private void checkPlayer(Fighter body) {
		
		if(!body.getBody().getLinearVelocity().isZero() && body.getCurrentStatus().equals(Status.IDLE)) {
			System.out.println("nsccsdcsdcsdcscsdcsdcscsdcsdc");
			body.getBody().setLinearVelocity(0,0);
		}
		
		if(body.getCurrentStatus().equals(Status.WALK) && body.getCurrentDirection()){
			body.getBody().setLinearVelocity(45,body.getBody().getLinearVelocity().y);
		}
		
		if(body.getCurrentStatus().equals(Status.WALK) && !body.getCurrentDirection()) {
			body.getBody().setLinearVelocity(-45,body.getBody().getLinearVelocity().y);
		}
	}
}
*/