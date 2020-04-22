package stage.controller;

import com.badlogic.gdx.*;
import com.badlogic.gdx.Input.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;

import stage.model.Direction;
import stage.model.Fighter;
import stage.model.Platform;
import stage.model.Trap;
import stage.view.FighterView;
import stage.view.PlatformsView;
import stage.view.StageView;
import stage.view.TrapView;
import stage.view.StageView.StageBounds;

import java.awt.Point;

import utility.KeyMapper;
import utility.StageData;

public class StageBuilder {
    
    private StageView playmap;
    private PlatformsView platformsView = new PlatformsView();
    private FighterView playersView = new FighterView();
    private TrapView trapview = new TrapView();
    
    private World world;
    private OrthographicCamera camera = new OrthographicCamera();

    private static final int PPM = 5;
    private static final Vector2 GRAVITY = new Vector2( 0, -9.8f * 20);
    
    private final StageData data;
    private final Game game;


    public StageBuilder(Game game, StageData info) {
    	this.game = game;
    	this.data = info;
        camera.setToOrtho(false, Gdx.graphics.getWidth() / PPM, Gdx.graphics.getHeight() / PPM);
        
        world = new World(GRAVITY, true);
        world.setContactFilter(new PlayerCollisionFilter());
        this.playmap = new StageView(this.world,this.camera, this.playersView,this.trapview, this.platformsView, info.getImgMap(), game);

        addBounds(-250, 250, -250, 250);
        new CollisionHandler(this.playmap);
    }
    
    public void buildBasic() {
    	Point platformpos = new Point((int)(camera.viewportWidth / 2),(int)(camera.viewportHeight / 2 - 10));

        addPlatform(new Point(platformpos.x, platformpos.y - 30), 50, 10, new Texture("1200px-SSBU-Battlefield.png"), 60, 40, new Vector2());
        addPlatform(new Point(platformpos.x + 80, platformpos.y - 20), 30, 50, new Texture("1200px-SSBU-Battlefield.png"), 30, 80, new Vector2(0,10));
        addPlatform(new Point(platformpos.x - 80, platformpos.y - 20), 30, 50, new Texture("1200px-SSBU-Battlefield.png"), 30, 80, new Vector2(0,10));
        addPlatform(new Point(platformpos.x, platformpos.y + 30), 10, 10, new Texture("1200px-SSBU-Battlefield.png"), 10, 10, new Vector2());
        addTrap(new Point(platformpos.x, platformpos.y+50), 5, 5);

        Point player1pos = new Point(platformpos.x - 80, platformpos.y + 20);
        addPlayer(player1pos, "Player" + data.getIndexPlayer1(),data.getPlayer1(), Direction.LEFT, new KeyMapper("keyPlayer1"));
        Point player2pos = new Point(platformpos.x + 80,platformpos.y + 20);
        addPlayer(player2pos, "Player" + data.getIndexPlayer2(),data.getPlayer2(), Direction.LEFT, new KeyMapper("keyPlayer2"));
  
        
        build();
    }
    
    private void addPlatform(Point position, float width, int height, Texture t, int imgWidth, int imgHeight, Vector2 drawOffset) {
		Platform p = new Platform(position, width, height, BodyType.StaticBody, this.world);
		this.platformsView.add(p, t, drawOffset, imgWidth, imgHeight);
	}

	public void addPlayer(Point position, String folder, String name, Direction direction, KeyMapper keyMap) {
    	Fighter p = new Fighter(position,10,15, this.world, direction, folder, name);
    	new InputController(p, this.playersView, keyMap);
    }
    
    public void addTrap(Point position, float width, float height) {
    	Trap t = new Trap(position, width, height, BodyType.StaticBody, this.world);
    	new TrapController(t, this.trapview);
    }
    
    public void addBounds(int x1, int x2, int y1, int y2) {
    	this.playmap.setStageBounds(new StageBounds(x1, y1, x2, y2));
    }
    
    public void build() {
    	this.game.setScreen(this.playmap);
    }
    
}
