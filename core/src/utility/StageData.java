package utility;

import com.badlogic.gdx.graphics.g2d.Sprite;

public class StageData {

    private String nameplayer1;
    private String nameplayer2;
    private int indexplayer1;
    private int indexplayer2;
    private Sprite imgmap;

    public StageData(String player1, String player2, int indexplayer1, int indexplayer2, Sprite imgmap) {
        this.nameplayer1 = player1;
        this.nameplayer2 = player2;
        this.indexplayer1 = indexplayer1;
        this.indexplayer2 = indexplayer2;
        this.imgmap = imgmap;
    }

    public String getPlayer1() {
        return this.nameplayer1;
    }

    public String getPlayer2() {
        return this.nameplayer2;
    }

    public int getImgplayer1() {
        return this.indexplayer1;
    }

    public int getImgplayer2() {
        return this.indexplayer2;
    }

    public Sprite getImgmap() {
        return this.imgmap;
    }
}
