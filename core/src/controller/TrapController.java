package controller;

import model.Trap;
import view.stage.TrapView;

public class TrapController {
    private Trap trapmodel;
    private TrapView view;

    public TrapController(Trap trapmodel,TrapView view) {
        this.trapmodel = trapmodel;
        this.view = view;
        this.view.setModel(this.trapmodel);
    }
}
