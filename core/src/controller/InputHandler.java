package controller;

import com.badlogic.gdx.*;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.joints.WeldJointDef;
import com.badlogic.gdx.utils.*;
import com.badlogic.gdx.utils.Timer.*;

import model.Attack;
import model.Direction;
import model.Fighter;
import model.Status;
import view.stage.FighterView;

import java.util.LinkedList;
import java.util.Optional;


public class InputHandler implements InputProcessor {

    private int left;
    private int right;
    private int jump;
    private int attack;
    private boolean flagAttack;
    private Fighter body;

    private LinkedList<Integer> buffer;
    private Integer daservire = 0;
    private Integer servito = 0;


    private Timer.Task destroy;
    private FighterView view;
    private Optional<Attack> atk1;

    public InputHandler(Fighter bodyO, int left, int right, int jump, int attack,FighterView view) {
        this.buffer = new LinkedList<Integer>();
        this.body =  bodyO;
        this.left = left;
        this.right = right;
        this.jump = jump;
        this.attack = attack;

        this.view = view;
        atk1 = Optional.empty();

        destroy = new Task() {
            @Override
            public void run() {
                atk1.get().getBody().getWorld().destroyBody(atk1.get().getBody());
                atk1 = Optional.empty();
                flagAttack = false;
                keyUp(-1);
            }
        };
    }

    public boolean keyDown(int keycode) {
        //il jump ha la priorità insieme all'attacco
        if (this.body.getCurrentStatus() != Status.HIT) {
            if (keycode == this.jump) {
                body.getBody().setLinearVelocity(body.getBody().getLinearVelocity().x, 100);
                this.servito = this.jump;
                body.setCurrentStatus(Status.JUMP);
                //il settaggio del player lo faccio nel controllo delle collissioni perché il player quando tocca il pavimento ha finito il jump
            }
            if (keycode == this.attack) {
                this.body.setCurrentStatus(Status.ATTACK1);
                this.body.getBody().setLinearVelocity(0, this.body.getBody().getLinearVelocity().y);
                tryAttack();
                this.servito = this.attack;
                this.flagAttack = true;
                body.setCurrentStatus(Status.ATTACK1);
                this.view.setElapsedTime2(0);
            }
            //movimento sinistra e sinistra
            if (this.enter(keycode)) {
                this.doMovement();
            }
        }
        return false;
    }
    
    @Override
    public boolean keyUp(int keycode) {
        if (this.body.getCurrentStatus() != Status.HIT) {
            if (this.exit(keycode) || keycode == this.jump || !flagAttack) {
                if (!this.buffer.isEmpty()) {
                    this.doMovement();
                } else {
                    body.getBody().setLinearVelocity(0, body.getBody().getLinearVelocity().y);
                    this.servito = -1;
                    body.setCurrentStatus(Status.IDLE);
                }
            }
        }
        if (this.body.getCurrentStatus() == Status.HIT) {
            this.buffer.clear();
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
    
    private boolean enter(int keycode) {
        if (keycode == this.left || keycode == this.right) {
            this.buffer.add(keycode);
            return true;
        }
        return false;
    }

    private boolean exit(int keycode) {
        if (this.buffer.contains((Integer)keycode)) {
            this.buffer.remove((Integer)keycode);
            return true;
        }
        return false;
    }

    private float impulso(int direzione) {
        if (direzione == this.left) {
            body.setCurrentDirection(Direction.LEFT);
            return -40;
        }
        body.setCurrentDirection(Direction.RIGHT);
        return 40;
    }

    private void doMovement() {
        this.daservire = this.buffer.getFirst();
        if (this.daservire != this.servito) {
            body.getBody().setLinearVelocity(this.impulso(daservire), body.getBody().getLinearVelocity().y);
            this.servito = this.daservire;
            body.setCurrentStatus(Status.WALK);
        }
    }

    private void manageJoint(Body playerBody, Body attackBody) {
        WeldJointDef def = new WeldJointDef();

        def.collideConnected = false;
        def.bodyA = playerBody;
        def.bodyB = attackBody;

        def.initialize(playerBody, attackBody, playerBody.getPosition());
        playerBody.getWorld().createJoint(def);
    }

    private void tryAttack() {
        if (!this.atk1.isPresent()) {
            atk1 = Optional.ofNullable(new Attack(this.body, 10, 10, 10, BodyType.DynamicBody));
            manageJoint(this.body.getBody(), atk1.get().getBody());
            Timer.schedule(destroy, 0.4f);
        }
    }
}
