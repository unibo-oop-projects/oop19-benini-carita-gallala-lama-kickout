package stage.model;


/**Entity which can be triggered by a player if set
 * */
public interface Trap extends Entity{
	
	public void trigger(Fighter player);

	public boolean isSet();
}
