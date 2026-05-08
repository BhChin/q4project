import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Bomb extends JButton{
	
	private boolean show = false;
	private boolean active;
	public Bomb() {
		active = (Math.random()<.50);
		super.setBackground(Color.green);
	}
	
	public boolean isActive() {
		return this.active;
	}

}
