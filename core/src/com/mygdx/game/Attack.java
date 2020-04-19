package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

public class Attack extends GenericEntity{
	GenericPlayer player;
	private float damage;
	
	//mi prendo nel costruttore il player che mi ha chiamato
	public Attack(GenericPlayer player, float width, float height, float damage, BodyType type) {
		super(player.getBody().getPosition().add(player.getCurrentDirection()? width : -width, 0), width, height, BodyType.DynamicBody, player.getBody().getWorld(), 0f);
		this.getBody().getFixtureList().first().setSensor(true);
		this.getBody().setUserData(this);
		this.player = player;
		this.damage = damage;
	}
	
	public GenericPlayer getPlayer() {
		return this.player;
	}
	
	public void trigger(GenericPlayer target) {
		target.setHit(damage, player.getCurrentDirection());
	}

}
