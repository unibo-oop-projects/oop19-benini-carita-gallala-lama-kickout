package com.mygdx.game;


import java.io.File;
import java.util.LinkedList;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;


public class GenericAssets {
	
	private int folder_length;
	private LinkedList<Sprite> images;
	private String folder;
	public GenericAssets(String folder) {
		this.folder = folder;
		this.images = this.loadImages();
		
	}
	
	private LinkedList<Sprite> loadImages(){
		
		this.folder_length = new File("../core/assets/"+folder).list().length;
		//System.out.println(this.folder_length);
		LinkedList<Sprite> temp = new LinkedList<>();
		
		for (int i = 0; i < this.folder_length; i++) {
				temp.add(new Sprite(new Texture(folder+"/map"+i+".jpg")));	
				System.out.println("temp");
		}
		
		return temp;
		
	}
	
	public Sprite getSprite(int index) {
		return this.images.get(index);
	}
	public int getFolderLenght() {
		return this.folder_length;
	}

}
