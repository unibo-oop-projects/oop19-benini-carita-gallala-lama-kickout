package stage.model;

public interface Attack extends Entity{
    public Fighter getFather();

	public void trigger(Fighter f);
}
