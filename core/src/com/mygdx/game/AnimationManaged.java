<<<<<<< HEAD
package com.mygdx.game;

import java.io.File;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class AnimationManaged {
	
	private Animation<TextureRegion> loadingbar;
	private TextureRegion[] loadingbarframes;
	private int folder_length;
	private String animation_folder;
	
	public AnimationManaged(String animation_folder) {
		this.animation_folder = animation_folder;
		//all the images are always stored in the folder assets
		this.folder_length = new File("../core/assets/"+this.animation_folder).list().length;
		this.loadingbarframes = new TextureRegion[folder_length];
		this.loadFramesOfLoadingbars();
		this.loadingbar = new Animation<>(1f/10f, loadingbarframes);
		
	}
	
	private void loadFramesOfLoadingbars() {
		//load all the images from the folder 
		for (int i = 0; i < this.folder_length; i++) {
			//this.loadingbarframes[i] = new TextureRegion(new Texture(this.animation_folder+"/output-onlinepngtools ("+i+").png"));
			this.loadingbarframes[i] = new TextureRegion(new Texture(this.animation_folder+"/"+i+".png"));
			
		}
	}

	public Animation<TextureRegion> getLoadingbar() {
		return this.loadingbar;
	}
	
	public long getAnimationDuration() {
		return (long) (this.loadingbar.getAnimationDuration()*1000);
	}
}
/*
=======
/*package com.mygdx.game;

import java.io.File;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class AnimationManaged {
	
	private Animation<TextureRegion> loadingbar;
	private TextureRegion[] loadingbarframes;
	private int folder_length;
	private float frameDuration = 1/5f;
	
	public AnimationManaged(String animation_folder) {
		//all the images are always stored in the folder assets
		this.folder_length = new File("../core/assets/"+animation_folder).list().length;
		this.loadingbarframes = new TextureRegion[folder_length];
		this.loadFramesOfLoadingbars();
		this.loadingbar = new Animation<>(this.frameDuration, loadingbarframes);
		
	}
	
	private void loadFramesOfLoadingbars() {
		//load all the images from the folder 
		for (int i = 0; i < this.folder_length; i++) {
			this.loadingbarframes[i] = new TextureRegion(new Texture("Loading_images/output-onlinepngtools ("+i+").png"));
		}
	}

	public Animation<TextureRegion> getLoadingbar() {
		return this.loadingbar;
	}
	
	public long getAnimationDuration() {
		return (long) (this.loadingbar.getAnimationDuration()*1000);
	}
}*/
>>>>>>> f4a7ed065654694f25bfc6ecdd78fc8f25e104ce
