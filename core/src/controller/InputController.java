package controller;

import model.Fighter;
import view.stage.FighterView;

public class InputController {

    private int left;
    private int right;
    private int jump;
    private int attack;

    private Fighter body;
    private FighterView view;

    public InputController(Fighter body, FighterView view, int left, int right, int jump,int attack) {
        this.left = left;
        this.right = right;
        this.jump = jump;
        this.attack = attack;

        this.body =  body;
        this.view = view;
        this.view.setListener(new InputHandler(this.body, this.left, this.right, this.jump, this.attack,this.view));
        this.view.setBodyPlayer(body);
    }
}
