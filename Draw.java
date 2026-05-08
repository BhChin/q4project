import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;
import javax.swing.Timer;

public class Draw extends JPanel implements ActionListener{
	
	int x = 10;
	int y =10;
	int dx=1;
	int dy=1;
	
	Timer t = new Timer(10,this);
	
	public Draw() {
		t.start();
	}
	
	public void actionPerformed(ActionEvent e) {
		x+=dx;
		y+=dy;
		
		repaint();
	}
	
	public void paint(Graphics g) {
		g.clearRect(0, 0, getWidth(), getHeight());
		g.drawRect(x, y, 10, 10);
	}

}
