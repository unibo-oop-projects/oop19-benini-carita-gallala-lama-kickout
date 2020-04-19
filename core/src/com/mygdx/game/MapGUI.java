package com.mygdx.game;




import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.*;

public class MapGUI implements GenericGUI{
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
	//private LinkedList<Sprite> mapimages;
	//private int folder_length;
	
	private Sprite selected;
	//private int indexS;
	
	//private ClickListener listener;
	
	//private GenericSwitchImages managerimages;
	public MapGUI() {
		
		//managerimages = new GenericSwitchImages(this,"Map_images");
/*
		listener = new ClickListener() {

			public void clicked(InputEvent event, float x, float y){
				//return true if pressed was arroxdx else is arrowsx
                indexS = getNextIndexS(event.getListenerActor().equals(arrowimagedx));
				selected = mapimages.get(indexS);
				tableplayers.clear();
				tableplayers.add(new Image(selected.getTexture()));
            }
        	
        };
*/		
		
		//mapimages = new LinkedList<>();
		//mapimages.addAll(loadImages("Map_images"));
		//selected = managerimages.getFirstimage();
		//indexS = 0;
		table = new Table();
		tableplayers = new Table();
		skin = new Skin(Gdx.files.internal("Skin/comic-ui.json"));
		
		playername = new Label("MAPPA", skin, "title");
		playername.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		//charactersimage = new Image(this.selected);
		arrowimagesx = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-3.png")));
		arrowimagedx = new ImageButton(new TextureRegionDrawable(new Texture("Untitled-2.png")));
		
		
	}
	
	public Sprite getSelected() {
		//this.selected = this.selected;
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
/*
	public LinkedList<Sprite> loadImages(String maps_folder){
		
		this.folder_length = new File("../core/assets/"+maps_folder).list().length;
		System.out.println(this.folder_length);
		LinkedList<Sprite> temp = new LinkedList<>();
		
		for (int i = 0; i < this.folder_length; i++) {
				temp.add(new Sprite(new Texture(maps_folder+"/map"+i+".jpg")));		
		}
		
		return temp;
		
	}
	
	private int getNextIndexS(boolean pressed) {
		if(pressed){
			indexS = (indexS+1)%folder_length;
		}else {
			indexS = indexS==0 ? folder_length-1 : indexS-1;
		}
		return indexS;
	}
*/	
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

	@Override
	public void setSelected(Sprite selected) {
		this.selected = selected;
		
	}
	public void setIndexselected(int indexselected) {
		
	}

}
