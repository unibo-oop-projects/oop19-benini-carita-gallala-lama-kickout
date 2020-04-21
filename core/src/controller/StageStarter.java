package controller;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.World;
import java.awt.Point;
import model.Direction;
import model.Fighter;
import model.Platform;
import model.Trap;
import utility.KeyMapper;
import utility.StageData;
import view.StageView;
import view.stage.FighterView;
import view.stage.TrapView;

public class StageStarter {
    private StageView playmap;

    private Platform platform;
    private Point platformpos;

    private FighterView playersView;

    private Fighter player;
    private Point player1pos;
    private InputController p1;
    private Fighter player2;
    private Point player2pos;
    private InputController p2;

    //private CollisionHandler contact;

    private TrapView trapview;
    private TrapController trapcontrol;
    private Trap trap;

    private World world;
    private OrthographicCamera camera;

    private static final int PPM = 5;
    private static final float GRAVITY = (float) -(9.8 * 20);

    public StageStarter(final Game game, final StageData info) {
        Gdx.graphics.setResizable(true);
        camera = new OrthographicCamera();

        camera.setToOrtho(false, Gdx.graphics.getWidth() / PPM,
                          Gdx.graphics.getHeight() / PPM);

        world = new World(new Vector2(0, GRAVITY), true);
        this.trapview = new TrapView();
        this.playersView = new FighterView();
        this.playmap = new StageView(this.world, this.camera,
                                     this.playersView, this.trapview,
                                     info.getImgMap(), game);

        this.platformpos = new Point((int)(camera.viewportWidth / 2),
                                     (int) ((camera.viewportHeight / 2) - 25));
        platform = new Platform(this.platformpos,camera.viewportWidth / 2 + 30, 12,
                                BodyType.StaticBody, world);

        this.trap = new Trap(new Point(this.platformpos.x, 50), 5, 5,
                             BodyType.StaticBody, this.world);
        this.trapcontrol = new TrapController(this.trap, this.trapview);

        this.player1pos = new Point(this.platformpos.x, this.platformpos.y + 20);
        player = new Fighter(this.player1pos, 10, 15,
                             BodyType.DynamicBody, world, Direction.RIGHT,
                             "Player" + info.getIndexPlayer1(),info.getPlayer1());
        p1 = new InputController(this.player, this.playersView,
                                 new KeyMapper("keyPlayer1"));

        this.player2pos = new Point(this.platformpos.x + 20,
                                    this.platformpos.y + 20);
        player2 = new Fighter(this.player2pos, 10, 15,
                              BodyType.DynamicBody, world, Direction.LEFT,
                              "Player" + info.getIndexPlayer2(),info.getPlayer2());
        p2 = new InputController(player2, this.playersView,
                                 new KeyMapper("keyPlayer2"));

        //contact = new CollisionHandler(this.playmap);

        game.setScreen(this.playmap);
    }
}
