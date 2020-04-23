package stage.controller;

import java.util.Optional;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;

import stage.model.Fighter;
import stage.model.StageBounds;
import stage.view.StageView;
import utility.KeyMapper;

public class StageController {
	
	private World world;
	private StageBounds worldBounds;
	private FightersController fighters;
	private StageView view;
	private Box2DDebugRenderer b;
	
	private static final Vector2 GRAVITY = new Vector2( 0, -9.8f * 20);
	
	public StageController(StageView view) {
		this.view = view;
		this.view.setController(this);
		fighters = new FightersController();
		fighters.setView(view.getPlayersView());
		this.world = new World(GRAVITY, true);
		world.setContactFilter(new PlayerCollisionFilter());
		world.setContactListener(new CollisionHandler());
		b = new Box2DDebugRenderer();
	}
	
	public void update() {
		world.step(1/60f, 8, 3);
		Optional<Fighter> f = fighters.isAnyoneOut(worldBounds);
		if(f.isPresent()) {
		   view.setEndingScreen(f.get()); 
		}
	}
    
    public StageBounds getStageBounds() {
		return worldBounds;
	}

	public void setStageBounds(StageBounds worldBounds) {
		this.worldBounds = worldBounds;
	}
	
	public World getWorld() {
		return this.world;
	}
	 
	public void addFighter(Fighter f, KeyMapper k) {
		this.fighters.addFighter(f, k);
	}
	
	public void debug(Matrix4 cam) {
		b.render(world, cam);
		
	}
}
