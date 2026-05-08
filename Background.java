import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.AffineTransform;
import java.net.URL;
import java.util.ArrayList;

public class Background{

	private Image img; 	
	private AffineTransform tx;
	int width, height;
	int x, y;						//position of the object
	double vx, vy; 					//movement variables
	boolean shouldBounce = true;
	boolean visible = false;
	double scaleWidth = 1.9;		 //change to scale image
	double scaleHeight = 1.5; //change to scale image 
	Laser laser;

	public Background(String filename) {
		img = getImage("/imgs/"+ filename); //load the image for Tree

		//alter these
		width = 500;
		height = 600;
		x = 0;
		y = 0;


		
		
		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									
	}

	
	public void changePicture(String newFileName) {
		img = getImage(newFileName);
		init(0, 0);
	}
	
	
	public void paint(Graphics g) {

	       
		if (visible) { 
	    	Graphics2D g2 = (Graphics2D) g;
	    	init(x,y);
	    	g2.drawImage(img, tx, null);
	    	
	    }
		

		

	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}

	private Image getImage(String path) {
		Image tempImage = null;
		try {
			URL imageURL = Background.class.getResource(path);
			tempImage = Toolkit.getDefaultToolkit().getImage(imageURL);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempImage;
	}
}