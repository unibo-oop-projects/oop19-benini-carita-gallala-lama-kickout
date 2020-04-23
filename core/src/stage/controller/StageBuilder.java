package stage.controller;

import java.lang.ModuleLayer.Controller;

import com.badlogic.gdx.*;
import com.badlogic.gdx.Input.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;

import menu.model.StageData;
import stage.model.Fighter.Direction;
import stage.model.BaseEntity;
import stage.model.BaseFighter;
import stage.model.BaseTrap;
import stage.view.FighterView;
import stage.view.PlatformsView;
import stage.view.StageView;
import stage.view.TrapView;
import stage.model.StageBounds;

import utility.KeyMapper;

public class StageBuilder {
    
    private StageView playmap;

    
    private OrthographicCamera camera = new OrthographicCamera();

    private static final int PPM = 5;
    
    
    private final StageData data;
    private final Game game;
	private StageController playContr;


    public StageBuilder(Game game, StageData info) {
    	this.game = game;
    	this.data = info;
        camera.setToOrtho(false, Gdx.graphics.getWidth() / PPM, Gdx.graphics.getHeight() / PPM);
        this.playmap = new StageView(this.camera, info.getImgMap(), game);
        this.playContr = new StageController(playmap);        
        addBounds( new Vector2(), 500, 400);
    }
    
    public void buildBasic() {
    	Vector2 platformpos = new Vector2( camera.viewportWidth / 2,  camera.viewportHeight / 2 - 10 );

        addPlatform(new Vector2(platformpos.x, platformpos.y - 30), 50, 10,
        		new Texture("1200px-SSBU-Battlefield.png"), 60, 40, new Vector2());
        addPlatform(new Vector2(platformpos.x + 80, platformpos.y - 20), 30, 50,
        		new Texture("1200px-SSBU-Battlefield.png"), 30, 80, new Vector2(0,10));
        addPlatform(new Vector2(platformpos.x - 80, platformpos.y - 20), 30, 50,
        		new Texture("1200px-SSBU-Battlefield.png"), 30, 80, new Vector2(0,10));
        addPlatform(new Vector2(platformpos.x, platformpos.y + 30), 10, 10,
        		new Texture("1200px-SSBU-Battlefield.png"), 10, 10, new Vector2());
        addTrap(new Vector2(platformpos.x, platformpos.y+50), 5, 5);

        Vector2 player1pos = new Vector2(platformpos.x - 80, platformpos.y + 20);
        addPlayer(player1pos, "Player" + data.getIndexPlayer1(),data.getPlayer1(), Direction.LEFT, new KeyMapper("keyPlayer1"));
        Vector2 player2pos = new Vector2(platformpos.x + 80,platformpos.y + 20);
        addPlayer(player2pos, "Player" + data.getIndexPlayer2(),data.getPlayer2(), Direction.LEFT, new KeyMapper("keyPlayer2"));
  
        
        build();
    }
    
    private void addPlatform(Vector2 position, float width, int height, Texture t, int imgWidth, int imgHeight, Vector2 drawOffset) {
		BaseEntity p = new BaseEntity(position, width, height, BodyType.StaticBody, playContr.getWorld());
		playmap.getPlatformsView().add(p, t, drawOffset, imgWidth, imgHeight);
	}

	public void addPlayer(Vector2 position, String folder, String name, Direction direction, KeyMapper keyMap) {
    	BaseFighter p = new BaseFighter(position,10,15, playContr.getWorld(), direction, folder, name);
    	playContr.addFighter(p, keyMap);
    }
    
    public void addTrap(Vector2 position, float width, float height) {
    	BaseTrap t = new BaseTrap(position, width, height, BodyType.StaticBody, playContr.getWorld());
    	new TrapController(t, playmap.getTrapsView());
    }
    
    public void addBounds(Vector2 p, int w, int h) {
    	this.playContr.setStageBounds(new StageBounds(p, w, h));
    }
    
    public void build() {
    	this.game.setScreen(this.playmap);
    }
    
}
