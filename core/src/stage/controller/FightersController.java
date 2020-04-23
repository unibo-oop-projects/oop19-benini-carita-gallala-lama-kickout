package stage.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;

import stage.model.Fighter;
import stage.model.StageBounds;
import stage.view.FighterView;
import utility.KeyMapper;

public class FightersController {
	private Map<Fighter, KeyMapper> players;
	private FighterView view;
	
	public FightersController() {
		this.players = new HashMap<Fighter, KeyMapper>();
	}
	
	public void addFighter(Fighter f, KeyMapper k) {
		players.put(f, k);
		this.view.setListener(new KeyboardListener(f,
                this.view,
                k));
		this.view.setBodyPlayer(f);
	}
	
	public Optional<Fighter> isAnyoneOut(final StageBounds bounds) {
	    for (Entry<Fighter, KeyMapper> fighter : players.entrySet()) {
            if(bounds.isOut(fighter.getKey().getPosition())) {
                return Optional.ofNullable(fighter.getKey());
            }
        }
	    return Optional.empty();
	}
	
	public void setView(FighterView view) {
		this.view = view;
	}
}
