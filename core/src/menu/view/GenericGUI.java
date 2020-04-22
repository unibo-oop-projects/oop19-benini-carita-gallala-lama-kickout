package menu.view;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public interface GenericGUI {
    public Table GUI();
    
    public Table getTableplayers();
    
    public ImageButton getArrowimagedx();
    
    public ImageButton getArrowimagesx();
    
    public void setListener(ClickListener listener);
    
    public void setSelected(Sprite selected);
    
    public void setIndexselected(int indexselected);
}
