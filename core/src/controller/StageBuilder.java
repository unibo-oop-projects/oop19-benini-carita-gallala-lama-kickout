package controller;

import com.badlogic.gdx.*;
import com.badlogic.gdx.Input.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import java.awt.Point;

import model.Direction;
import model.Fighter;
import model.Platform;
import model.Trap;
import utility.KeyMapper;
import utility.StageData;
import view.StageView;
import view.stage.FighterView;
import view.stage.PlatformsView;
import view.stage.TrapView;

public class StageBuilder {
    
    private StageView playmap;
    private PlatformsView platformsView;
    private FighterView playersView;
    private TrapView trapview;
    
    private World world;
    private OrthographicCamera camera = new OrthographicCamera();

    private static final int PPM = 5;
    
    private final StageData data;
    private final Game game;


    public StageBuilder(Game game, StageData info) {
    	this.game = game;
    	this.data = info;
        camera.setToOrtho(false, Gdx.graphics.getWidth() / PPM, Gdx.graphics.getHeight() / PPM);
        
        float gravity = (float) -(9.8 * 20);
        world = new World(new Vector2(0,gravity), true);
        world.setContactFilter(new PlayerCollisionFilter());
        
        this.trapview = new TrapView();
        this.playersView = new FighterView();
        this.platformsView = new PlatformsView();
        this.playmap = new StageView(this.world,this.camera, this.playersView,this.trapview, this.platformsView,info.getImgMap(), game);

        new CollisionHandler(this.playmap);
    }
    
    public void buildBasic() {
    	Point platformpos = new Point((int)(camera.viewportWidth / 2),(int)(camera.viewportHeight / 2 - 10));

        addPlatform(new Point(platformpos.x - 50, platformpos.y), 50, 10, new Texture("1200px-SSBU-Battlefield.png"), 60, 40, new Vector2());
        addPlatform(new Point(platformpos.x + 50, platformpos.y), 50, 10, new Texture("1200px-SSBU-Battlefield.png"), 60, 40, new Vector2());
        addPlatform(new Point(platformpos.x, platformpos.y - 30), 50, 10, new Texture("1200px-SSBU-Battlefield.png"), 60, 40, new Vector2());
        addTrap(new Point(platformpos.x, platformpos.y+50), 5, 5);

        Point player1pos = new Point(platformpos.x - 50, platformpos.y + 20);
        addPlayer(player1pos, "Player" + data.getIndexPlayer1(),data.getPlayer1(), Direction.LEFT, new KeyMapper("keyPlayer1"));
        Point player2pos = new Point(platformpos.x + 50,platformpos.y + 20);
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
    
    public void build() {
    	this.game.setScreen(this.playmap);
    }
    
}
