package controller;

import model.Fighter;
import utility.KeyMap;
import view.stage.FighterView;

public class InputController {

    private KeyMap keyMap;

    private Fighter body;
    private FighterView view;

    public InputController(final Fighter body, final FighterView view,
                           final KeyMap keyMap) {
        this.keyMap = keyMap;

        this.body =  body;
        this.view = view;
        this.view.setListener(new InputHandler(this.body,
                                               this.view,
                                               this.keyMap));
        this.view.setBodyPlayer(body);
    }
}
