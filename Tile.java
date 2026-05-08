import java.awt.Color;

import javax.swing.JButton;

public class Tile extends JButton{
	private boolean vacant;
	
	public Tile() {
		super.setBackground(Color.blue);
		this.setEnabled(false);
		vacant=true;
	}

}
