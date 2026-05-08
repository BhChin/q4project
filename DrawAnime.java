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

public class DrawAnime{

	private Image img; 	
	private AffineTransform tx;
	int width, height;
	int x, y;						//position of the object
	double vx, vy; 					//movement variables
	boolean shouldBounce = true;
	boolean visible = true;
	double scaleWidth = 1.75;		 //change to scale image
	double scaleHeight = 1.75; //change to scale image 
	boolean Draw = false;
	boolean Lasers = false;
	boolean Select = false;
	long timer = 0;
	ArrayList<Laser> lasers = new ArrayList<Laser>();

	public DrawAnime(String filename) {
		img = getImage("/imgs/"+ filename); //load the image for Tree

		//alter these
		width = 300;
		height = 300;
		x = 100;
		y = 325;
		vx = -.5;

		
		
		
		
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
	
		

	

		
		
		
		
		
			
		
		
		
		

	}
	
	public void makeLasers() {
		System.out.println("roblox");
		for(int i = 0; i<20;i++) {
			lasers.add(new Laser("laser.png"));
		}
	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}

	private Image getImage(String path) {
		Image tempImage = null;
		try {
			URL imageURL = DrawAnime.class.getResource(path);
			tempImage = Toolkit.getDefaultToolkit().getImage(imageURL);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempImage;
	}
}