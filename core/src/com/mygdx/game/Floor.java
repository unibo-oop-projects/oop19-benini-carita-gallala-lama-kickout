package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import java.awt.Point;
import com.mygdx.game.Entity.Type;

public class Floor {
	
	private int width;
	private int height;
	
	public Floor(int width, int height) {
		
		this.width = width;
		this.height = height;
		
		
		
		
	}
	
	private void createFloor() {
		//il floor è la somma di tanti quadratini messi l'uno vicino all'altro
		float floorScale = 1f;//dice l'altezza del pavimento
		
		for(int i=0; i < 30; i++) {
				//point decide dove posizione il quadratino nel mondo
				//gli passo il world cosi crea il pavimento nel nostro mondo
			//	stage.addActor(new Entity("tileset/Tiles/Tile (2).png",new Point(2*i,5),world,BodyType.StaticBody,worldToSceneRatio,floorScale, Type.SCENE));
		}
		
	}

}
