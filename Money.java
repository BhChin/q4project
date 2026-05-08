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

public class Money{

	private Image img; 	
	private AffineTransform tx;
	int width, height;
	int x, y;						//position of the object
	double vx, vy; 		
	double amp = 300; // amplitude of the sway
	double freq = 0.01;//movement variables
	boolean shouldBounce = true;
	boolean visible = true;
	double scaleWidth = 1;		 //change to scale image
	double scaleHeight = 1; //change to scale image 
	private int sun = 0;

	public Money(String filename) {
		img = getImage("/imgs/"+ filename); //load the image for Tree

		//alter these
		width = 100;
		height = 100;
		x = 1000;
		y = 300;
		vx = 6;
		vy = 2;
		
		
		
		
		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}

	
	public void changePicture(String newFileName) {
		img = getImage(newFileName);
		init(0, 0);
	}
	
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		
		
	       
		if (visible) { 
	    	Graphics2D g2 = (Graphics2D) g;
	    	init(x,y);
	    	g2.drawImage(img, tx, null);
	    	
	    }
		
		
		if ((y <= 0 || y + height >= 750) && shouldBounce) {
            vy *= -1;
        }

       
        y += vy;

        x = (int) (400 + amp * Math.sin(freq* y)); 


		
		
		
		

	}
	
	public int getSun() {
		return sun;
	}
	
	public void setSun(int a) {
		sun = sun + a;
	}
	
	
	
	
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}

	private Image getImage(String path) {
		Image tempImage = null;
		try {
			URL imageURL = DrawSigma.class.getResource(path);
			tempImage = Toolkit.getDefaultToolkit().getImage(imageURL);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempImage;
	}
}

