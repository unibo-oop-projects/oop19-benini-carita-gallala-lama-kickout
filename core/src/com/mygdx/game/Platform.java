package com.mygdx.game;

import java.awt.Point;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.World;

public class Platform  extends GenericEntity{

	public Platform(Point point, float width, float height, BodyType type, World world, float friction) {
		super(point, width, height, type, world, friction);
	}

}