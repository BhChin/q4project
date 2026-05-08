import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BombClickListener implements ActionListener{

	//the button attached to this listener
	private Bomb daBomb;
	
	public BombClickListener(Bomb bomb) {
		this.daBomb=bomb;
	}
	@Override
	public void actionPerformed(ActionEvent arg0) {
	
		//update the button to be red if it's a bomb
		//change the text to "*"
		if(daBomb.isActive()) {
			daBomb.setBackground(Color.red);
			daBomb.setText("*");
		} else {
			daBomb.setBackground(Color.pink);
		}
		//one time use!!!!!!!!!!!!!!!!!!!!!!!
		daBomb.setEnabled(false);
	}

}
