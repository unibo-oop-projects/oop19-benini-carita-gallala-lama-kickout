package stage.view;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import stage.model.Fighter.Status;
import utility.AnimationGenerator;

import java.util.HashMap;

public class AnimationManager {

    final String playerName;

    private HashMap<Status,Animation<TextureRegion>> stageMap;

    public AnimationManager(final String playerName) {
        this.playerName = playerName;
        stageMap = new HashMap<Status,Animation<TextureRegion>>();
        this.mapGenerator();
    }
    
    //restituisce gli sprite caricati sulla mappa
    public Animation<TextureRegion>  getAnimation(final Status status) {
        return stageMap.get(status);
    }

    //Questa funzione carica sulla Hashmap tutti gli sprite
    private void mapGenerator() {
        for (Status status: Status.values()) {
            stageMap.put(status, new AnimationGenerator(this.playerName + "/" + status.getString()).getAnimation());
        }
    }

}
