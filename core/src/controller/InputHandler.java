package controller;

import java.util.LinkedList;

import com.badlogic.gdx.InputProcessor;

import model.Fighter;
import model.Status;
import utility.KeyMap;
import view.stage.FighterView;

public class InputHandler implements InputProcessor {

    private KeyMap keyMap;
    private boolean flagAttack;
    private Fighter body;
    private FighterView view;
    private MovesetManager movesetManager;

    private static final float ZERO_MOVEMENT = 0;

    public InputHandler(final Fighter bodyO, final FighterView view, final KeyMap keyMap) {
        this.body =  bodyO;
        this.keyMap = keyMap;
        this.view = view;
       
        movesetManager = new MovesetManager(this, this.body, this.keyMap,this.view);
 
    }

    @Override
    public boolean keyDown(int keycode) {

        if (this.body.getCurrentStatus() != Status.HIT) {
        	
            if (keycode == this.keyMap.getJump()) {
            	this.movesetManager.jump();
            }

            if (keycode == this.keyMap.getAttack()) {
            	this.movesetManager.attack();
            }

            if (this.movesetManager.enter(keycode)) {
                this.movesetManager.doMovement();
            }
        }
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
    
        if (this.body.getCurrentStatus() != Status.HIT) {
            if (this.movesetManager.exit(keycode) || keycode == this.keyMap.getJump() || !flagAttack) {
                if (!this.movesetManager.getBuffer().isEmpty()) {
                    System.out.println("sono qui");
                    this.movesetManager.doMovement();
                } else {
                    body.getBody().setLinearVelocity(ZERO_MOVEMENT,
                                                     body.getBody()
                                                         .getLinearVelocity().y);
                    body.setCurrentStatus(Status.IDLE);
                }
            }
        }
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(int amount) {
        return false;
    }

	public boolean isFlagAttack() {
		return flagAttack;
	}

	public void setFlagAttack(boolean flagAttack) {
		this.flagAttack = flagAttack;
	}
    
    
}