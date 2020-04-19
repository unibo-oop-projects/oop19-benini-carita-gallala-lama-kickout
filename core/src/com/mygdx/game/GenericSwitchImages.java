package com.mygdx.game;

import java.io.File;
import java.util.LinkedList;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class GenericSwitchImages {
	

	private int indexS;
	private ClickListener listener;
	private Sprite selected;
 
	private GenericGUI GUI;
	private GenericAssets assets;	
	public GenericSwitchImages(GenericGUI GUI,GenericAssets playerassets) {
		this.GUI = GUI;
		this.assets = playerassets;
		
		this.listener = this.clickListener();
		this.selected = this.assets.getSprite(0);
		this.GUI.setListener(this.clickListener());
		this.GUI.setSelected(this.selected);
	}
	
	private ClickListener clickListener() {
		ClickListener temp = new ClickListener() {

			public void clicked(InputEvent event, float x, float y){
				//return true if pressed was arroxdx else is arrowsx
                indexS = getNextIndexS(event.getListenerActor().equals(GUI.getArrowimagedx()));
                //System.out.println(event.getListenerActor().equals(GUI.getArrowimagedx()));
				//selected = images.get(indexS);
				selected = assets.getSprite(indexS);
				GUI.setSelected(selected);
				GUI.setIndexselected(indexS);
				GUI.getTableplayers().clear();
				GUI.getTableplayers().add(new Image(selected.getTexture()));
				
            }
        	
        };
        return temp;
	}
	
	private int getNextIndexS(boolean pressed) {
		if(pressed){
			indexS = (indexS+1)%this.assets.getFolderLenght();
		}else {
			indexS = (indexS==0) ? this.assets.getFolderLenght()-1 : indexS-1;
		}
		return indexS;
	}

	public Sprite getSelected() {
		return this.selected;
	}
	public GenericGUI getGUI() {
		return this.GUI;
	}

}
