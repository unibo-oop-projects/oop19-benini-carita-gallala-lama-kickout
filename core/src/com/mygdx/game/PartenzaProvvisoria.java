package com.mygdx.game;

import com.badlogic.gdx.*;
import com.badlogic.gdx.Input.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.BodyDef.*;
import java.awt.Point;

public class PartenzaProvvisoria {
	private PlayMap playmap;
	
	
	private Platform platform;
	private Point platformpos;
	
	private PlayersView playersView;
	
	private GenericPlayer player;
	private Point player1pos;
	private GenericController2 p1;
	private GenericPlayer player2;
	private Point player2pos;
	private GenericController2 p2;
	
	private ProvaContatto contact;
	
	private TrapView trapview;
	private ControllerTrap trapcontrol;
	private Trappola trap;
	
	private World world;
	private OrthographicCamera camera;
	
	private static final int PPM = 5;
	/*
	@Override
	public void create() {
		
		
		camera = new OrthographicCamera();
		
		camera.setToOrtho(false, Gdx.graphics.getWidth()/PPM, Gdx.graphics.getHeight()/PPM);
		
		//TODO renderla una costastante
		float gravity = (float) -(9.8*20);
		world = new World(new Vector2(0,gravity), true);
		this.trapview = new TrapView();
		this.playersView = new PlayersView("nome1", "nome2");
		this.playmap = new PlayMap(this.world,this.camera, this.playersView,this.trapview);
		
		//la piattaforma non ha controller quindi non la passo per il momento, dovrai farlo più avanti dato che ti serve sapere le varie informazioni cosi da disegnare l'immagine
		this.platformpos = new Point(camera.viewportWidth/2,(camera.viewportHeight/2)-25);
		platform = new Platform(this.platformpos,camera.viewportWidth/2+30, 12, BodyType.StaticBody, world,0f);
		
		

		this.trap = new Trappola(this.platformpos.translate(0, 50), 5, 5, BodyType.StaticBody, this.world, 0); 
		this.trapcontrol = new ControllerTrap(this.trap, this.trapview);
		
		this.player1pos = new Point(this.platformpos.x,this.platformpos.y+20);
		player = new GenericPlayer(this.player1pos,10, 20, BodyType.DynamicBody, world,0,true);
		p1 = new GenericController2(this.player,this.playersView, Keys.Q, Keys.D, Keys.SPACE,Keys.F);
		
		this.player2pos = new Point(this.platformpos.x+20,this.platformpos.y+20);
		player2 = new GenericPlayer(this.player2pos,10, 20, BodyType.DynamicBody, world,0,false);
		p2 = new GenericController2(player2,this.playersView, Keys.LEFT, Keys.RIGHT, Keys.UP,Keys.M);
		
		
		contact = new ProvaContatto(this.playmap);
		
		this.setScreen(this.playmap);
		
	}
	*/
	public PartenzaProvvisoria(Game game, InformationForMap info) {
		camera = new OrthographicCamera();
		
		camera.setToOrtho(false, Gdx.graphics.getWidth()/PPM, Gdx.graphics.getHeight()/PPM);
		
		//TODO renderla una costastante
		float gravity = (float) -(9.8*20);
		world = new World(new Vector2(0,gravity), true);
		this.trapview = new TrapView();
		this.playersView = new PlayersView("Player"+info.getImgplayer1(), "nome2");
		this.playmap = new PlayMap(this.world,this.camera, this.playersView,this.trapview,info.getImgmap());
		
		//la piattaforma non ha controller quindi non la passo per il momento, dovrai farlo più avanti dato che ti serve sapere le varie informazioni cosi da disegnare l'immagine
		this.platformpos = new Point((int)camera.viewportWidth/2,(int)(camera.viewportHeight/2)-25);
		platform = new Platform(this.platformpos,camera.viewportWidth/2+30, 12, BodyType.StaticBody, world,0f);
		
		

		this.trap = new Trappola(new Point(this.platformpos.x, this.platformpos.y+50), 5, 5, BodyType.StaticBody, this.world, 0); 
		this.trapcontrol = new ControllerTrap(this.trap, this.trapview);
		
		this.player1pos = new Point(this.platformpos.x,this.platformpos.y+20);
		player = new GenericPlayer(this.player1pos,10, 15, BodyType.DynamicBody, world,0,true);
		p1 = new GenericController2(this.player,this.playersView, Keys.Q, Keys.D, Keys.SPACE,Keys.F);
		
		this.player2pos = new Point(this.platformpos.x+20,this.platformpos.y+20);
		player2 = new GenericPlayer(this.player2pos,10, 15, BodyType.DynamicBody, world,0,false);
		p2 = new GenericController2(player2,this.playersView, Keys.LEFT, Keys.RIGHT, Keys.UP,Keys.M);
		
		
		contact = new ProvaContatto(this.playmap);
		
		game.setScreen(this.playmap);
	}

}
