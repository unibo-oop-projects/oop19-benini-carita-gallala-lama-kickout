package stage.model;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.joints.WeldJointDef;

public class Attack extends Entity {
    Fighter player;
    private float damage;

    //mi prendo nel costruttore il player che mi ha chiamato
    public Attack(Fighter player, float width, float height, float damage) {
        super(player.getBody().getPosition().add(player.getCurrentDirection().equals(Direction.RIGHT) ? width : -width, 0), width, height, BodyType.DynamicBody, player.getBody().getWorld());
        this.getBody().getFixtureList().first().setSensor(true);
        this.getBody().setUserData(this);
        this.player = player;
        this.damage = damage;
        manageJoint();
    }
    
    private void manageJoint() {
        WeldJointDef def = new WeldJointDef();
        def.collideConnected = false;
        Body playerBody = this.player.getBody();
        Body attackBody = this.getBody();
        def.bodyA = playerBody;
        def.bodyB = attackBody;
        def.initialize(playerBody, attackBody, playerBody.getPosition());
        playerBody.getWorld().createJoint(def);
    }

    public Fighter getPlayer() {
        return this.player;
    }

    public void trigger(Fighter target, Vector2 hitDirection) {
    	Vector2 p = this.player.getBody().getPosition();
    	Vector2 a = this.getBody().getPosition();
    	Vector2 attackDirection = a.sub(p).nor();
    	if(Math.signum(attackDirection.x) ==
    			- Math.signum(hitDirection.x)) {	//se quello colpito si trovava in realtà "dietro"
    		target.setHit(damage, attackDirection);		//il danno glielo faccio avere con verso concorde a quello dell'attacco (Attack-playerAttaccante)
    	}else {
    		target.setHit(damage, hitDirection);		//in caso normale,il verso è dato dal vettore playerColpito-Attack
    	}
    }
}