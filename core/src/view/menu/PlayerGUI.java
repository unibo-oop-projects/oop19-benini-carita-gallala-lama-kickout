package view.menu;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.*;

public class PlayerGUI implements GenericGUI {

    private Label playername;
    private Label character;
    private final float distancecharacter = 10;
    private TextField playertext;
    private Image charactersimage;
    private ImageButton arrowimagesx;
    private ImageButton arrowimagedx; 
    private final float arrowsize = 75;

    private Sprite selected;

    private Skin skin;

    private Table table;
    private Table tableplayers;
    private final float tableplayerswidth = 150;
    private final float tableplayersheigth = 75;

    private int indexselected;

    public PlayerGUI() {
        table = new Table();
        tableplayers = new Table();
        skin = new Skin(Gdx.files.internal("Skin/comic-ui.json"));
        playername = new Label("Inserisci nome:", skin);
        character = new Label("Scegli personaggio", skin);
        playertext = new TextField("", skin);

        arrowimagesx = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-3.png")));
        arrowimagedx = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-2.png")));
    }

    public Table GUI() {
        charactersimage = new Image(this.getSelected());
        tableplayers.add(charactersimage);
        table.add(playername);
        table.add();
        table.add();
        table.add(character).padBottom(this.distancecharacter);
        table.row();
        table.add(playertext);
        table.add().expandX();
        table.add(arrowimagesx).size(this.arrowsize);
        table.add(tableplayers).size(this.tableplayerswidth, this.tableplayersheigth);
        table.add(arrowimagedx).size(this.arrowsize);

        return table;
    }

    public Table getTableplayers() {
        return this.tableplayers;
    }

    public ImageButton getArrowimagedx() {
        return this.arrowimagedx;
    }

    public ImageButton getArrowimagesx() {
        return this.arrowimagesx;
    }

    public Sprite getSelected() {
        return this.selected;
    }

    public String getPlayertext() {
        return this.playertext.getText();
    }

    public void setListener(ClickListener listener) {
        arrowimagesx.addListener(listener);
        arrowimagedx.addListener(listener);
    }

    public void setSelected(Sprite selected) {
        this.selected = selected;
    }

    public int getIndexselected() {
        return this.indexselected;
    }

    public void setIndexselected(int indexselected) {
        this.indexselected = indexselected;
    }
}
