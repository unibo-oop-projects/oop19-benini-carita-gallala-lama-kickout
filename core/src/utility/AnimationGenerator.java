package utility;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import java.io.File;


public class AnimationGenerator {

    private Animation<TextureRegion> loadingbar;
    private TextureRegion[] loadingbarframes;
    private int folderlength;
    private String animationfolder;

    public AnimationGenerator(String animationfolder) {
        this.animationfolder = animationfolder;
        //all the images are always stored in the folder assets
        this.folderlength = new File("../core/assets/" + this.animationfolder).list().length;
        this.loadingbarframes = new TextureRegion[folderlength];
        this.loadFramesOfLoadingbars();
        this.loadingbar = new Animation<>(1 / 10f, loadingbarframes);
    }

    private void loadFramesOfLoadingbars() {
        //load all the images from the folder 
        for (int i = 0; i < this.folderlength; i++) {
            this.loadingbarframes[i] = new TextureRegion(new Texture(this.animationfolder + "/" + i + ".png"));
        }
    }

    public Animation<TextureRegion> getLoadingbar() {
        return this.loadingbar;
    }
}
