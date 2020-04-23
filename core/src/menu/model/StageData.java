package menu.model;

import com.badlogic.gdx.graphics.g2d.Sprite;

public class StageData {
    private String namePlayer1;
    private String namePlayer2;
    private int indexPlayer1;
    private int indexPlayer2;
    private Sprite imgMap;
    
    public StageData(int indexPlayer1, int indexPlayer2, Sprite imgMap) {
    	this.indexPlayer1 = indexPlayer1;
    	this.indexPlayer2 = indexPlayer2;
    	this.imgMap = imgMap;
	}

    public String getPlayer1() {
        return this.namePlayer1;
    }

    public String getPlayer2() {
        return this.namePlayer2;
    }

    public int getIndexPlayer1() {
        return this.indexPlayer1;
    }

    public int getIndexPlayer2() {
        return this.indexPlayer2;
    }

    public Sprite getImgMap() {
        return this.imgMap;
    }

    public void setNamePlayer1(final String namePlayer1) {
        this.namePlayer1 = namePlayer1;
    }

    public void setNamePlayer2(final String namePlayer2) {
        this.namePlayer2 = namePlayer2;
    }

    public void setIndexPlayer1(final int indexPlayer1) {
        this.indexPlayer1 = indexPlayer1;
    }

    public void setIndexPlayer2(final int indexPlayer2) {
        this.indexPlayer2 = indexPlayer2;
    }

    public void setImgMap(final Sprite imgMap) {
        this.imgMap = imgMap;
    }
}
