package model.menu;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import java.io.File;
import java.util.LinkedList;

public class Assets {

    private int folderlength;
    private LinkedList<Sprite> images;
    private String folder;

    public Assets(String folder) {
        this.folder = folder;
        this.images = this.loadImages();
    }

    private LinkedList<Sprite> loadImages() {

        this.folderlength = new File("../core/assets/" + folder).list().length;
        LinkedList<Sprite> temp = new LinkedList<>();

        for (int i = 0; i < this.folderlength; i++) {
            temp.add(new Sprite(new Texture(folder + "/" + i + ".jpg")));
        }
        return temp;
    }

    public Sprite getSprite(int index) {
        return this.images.get(index);
    }
    
    public int getFolderLenght() {
        return this.folderlength;
    }
}
