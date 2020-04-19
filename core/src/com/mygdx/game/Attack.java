package com.mygdx.game;

import java.awt.Point;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

public class Attack extends GenericEntity{
	
	Player player;
	private float damage;
	
	public Attack(Player player, float width, float height, float damage, BodyType type) {
		super(new Point((int) (player.getCurrentDirection()? width : -width), 0), width, height, BodyType.DynamicBody, player.getBody().getWorld(), 0f);
		this.getBody().getFixtureList().first().setSensor(true);
		this.getBody().setUserData(this);
		this.player = player;
		this.damage = damage;
	}
	
	public Player getPlayer() {
		return this.player;
	}
	
	public void trigger(Player target) {
		target.setHit(damage, player.getCurrentDirection());
	}
	
}
