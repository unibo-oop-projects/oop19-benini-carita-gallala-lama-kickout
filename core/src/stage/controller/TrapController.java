package stage.controller;

import stage.model.Trap;
import stage.view.TrapView;

public class TrapController {
    private Trap trapmodel;
    private TrapView view;

    public TrapController(Trap model,TrapView view) {
        this.trapmodel = model;
        this.view = view;
        this.view.setModel(this.trapmodel);
    }
}
