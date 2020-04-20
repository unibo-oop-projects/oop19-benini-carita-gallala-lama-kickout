package model;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

public class Attack extends Entity {
    Fighter player;
    private float damage;

    //mi prendo nel costruttore il player che mi ha chiamato
    public Attack(Fighter player, float width, float height, float damage, BodyType type) {
        super(player.getBody().getPosition().add(player.getCurrentDirection().equals(Direction.RIGHT) ? width : -width, 0), width, height, BodyType.DynamicBody, player.getBody().getWorld(), 0f);
        this.getBody().getFixtureList().first().setSensor(true);
        this.getBody().setUserData(this);
        this.player = player;
        this.damage = damage;
    }

    public Fighter getPlayer() {
        return this.player;
    }

    public void trigger(Fighter target) {
        target.setHit(damage, player.getCurrentDirection());
    }
}
