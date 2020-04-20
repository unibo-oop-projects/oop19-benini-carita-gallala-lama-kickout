package controller;

import com.badlogic.gdx.*;
import com.badlogic.gdx.Input.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import java.awt.Point;


import model.Fighter;
import model.Platform;
import model.Trap;
import utility.StageData;
import view.StageView;
import view.stage.FighterView;
import view.stage.TrapView;

public class StageStarter {
    
    view.StageView playmap;

    private Platform platform;
    private Point platformpos;

    private FighterView playersView;

    private Fighter player;
    private Point player1pos;
    private InputController p1;
    private Fighter player2;
    private Point player2pos;
    private InputController p2;

    private CollisionHandler contact;

    private TrapView trapview;
    private TrapController trapcontrol;
    private Trap trap;

    private World world;
    private OrthographicCamera camera;

    private static final int PPM = 5;

    public StageStarter(Game game, StageData info) {
        camera = new OrthographicCamera();

        camera.setToOrtho(false, Gdx.graphics.getWidth() / PPM, Gdx.graphics.getHeight() / PPM);

        //TODO renderla una costastante
        float gravity = (float) -(9.8 * 20);
        world = new World(new Vector2(0,gravity), true);
        world.setContactFilter(new PlayerCollisionFilter());
        this.trapview = new TrapView();
        this.playersView = new FighterView();
        this.playmap = new StageView(this.world,this.camera, this.playersView,this.trapview,info.getImgmap(), game);

        //la piattaforma non ha controller quindi non la passo per il momento, dovrai farlo più avanti dato che ti serve sapere le varie informazioni cosi da disegnare l'immagine
        this.platformpos = new Point((int)(camera.viewportWidth / 2),(int)((camera.viewportHeight / 2) - 25));
        platform = new Platform(this.platformpos,camera.viewportWidth / 2 + 30, 12, BodyType.StaticBody, world,0f);

        this.trap = new Trap(new Point(this.platformpos.x, this.platformpos.y+50), 5, 5, BodyType.StaticBody, this.world, 0); 
        this.trapcontrol = new TrapController(this.trap, this.trapview);

        this.player1pos = new Point(this.platformpos.x,this.platformpos.y + 20);
        player = new Fighter(this.player1pos,10, 15, BodyType.DynamicBody, world,0,true,"Player"+info.getImgplayer1());
        p1 = new InputController(this.player,this.playersView, Keys.Q, Keys.D, Keys.SPACE,Keys.F);

        this.player2pos = new Point(this.platformpos.x + 20,this.platformpos.y + 20);
        player2 = new Fighter(this.player2pos,10, 15, BodyType.DynamicBody, world,0,false,"Player"+info.getImgplayer2());
        p2 = new InputController(player2,this.playersView, Keys.LEFT, Keys.RIGHT, Keys.UP,Keys.M);

        contact = new CollisionHandler(this.playmap);

        game.setScreen(this.playmap);
    }
}
