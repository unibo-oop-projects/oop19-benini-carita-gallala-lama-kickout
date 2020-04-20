package view.menu;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.*;

public class MapGUI implements GenericGUI {
    private Label playername;
    private Image charactersimage;
    private ImageButton arrowimagesx;
    private ImageButton arrowimagedx; 
    private final float arrowsize = 75;

    private Skin skin;

    private Table table;
    private Table tableplayers;
    private final float tableplayerswidth = 150;
    private final float tableplayersheigth = 75;
	private Sprite selected;

    public MapGUI() {
        table = new Table();
        tableplayers = new Table();
        skin = new Skin(Gdx.files.internal("Skin/comic-ui.json"));

        playername = new Label("MAPPA", skin, "title");
        playername.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        arrowimagesx = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-3.png")));
        arrowimagedx = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-2.png")));
    }

    public Sprite getSelected() {
        this.selected.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        return this.selected;
    }

    public Table GUI() {
        charactersimage = new Image(this.getSelected());
        tableplayers.add(charactersimage);
        tableplayers.add();
        table.add(playername);
        table.add().expandX();
        table.add(arrowimagesx).size(this.arrowsize);
        table.add(tableplayers).size(this.tableplayerswidth, this.tableplayersheigth);
        table.add(arrowimagedx).size(this.arrowsize);

        return table;
    }

    public Table getTableplayers() {
        return this.tableplayers;
    }

    public ImageButton getArrowimagesx() {
        return this.arrowimagesx;
    }

    public ImageButton getArrowimagedx() {
        return this.arrowimagedx;
    }
    
    public void setListener(ClickListener listener) {
        arrowimagesx.addListener(listener);
        arrowimagedx.addListener(listener);
    }

    public void setSelected(Sprite selected) {
        this.selected = selected;
    }
    
    public void setIndexselected(int indexselected) {
    }
}
