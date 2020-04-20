package controller.menu;


import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import model.menu.Assets;
import view.menu.GenericGUI;

public class ImageSelector {


    private int indexS;
    private Sprite selected;
 
    private GenericGUI GUI;
    private Assets assets;

    public ImageSelector(GenericGUI GUI,Assets playerassets) {
        this.GUI = GUI;
        this.assets = playerassets;

        this.selected = this.assets.getSprite(0);
        this.GUI.setListener(this.clickListener());
        this.GUI.setSelected(this.selected);
    }

    private ClickListener clickListener() {
        ClickListener temp = new ClickListener() {

            public void clicked(InputEvent event, float x, float y) {
                //return true if pressed was arroxdx else is arrowsx
                indexS = getNextIndexS(event.getListenerActor().equals(GUI.getArrowimagedx()));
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
        if (pressed) {
            indexS = (indexS + 1) % this.assets.getFolderLenght();
        } else {
            indexS = (indexS == 0) ? this.assets.getFolderLenght() - 1 : indexS - 1;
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
