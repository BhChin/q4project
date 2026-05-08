import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class GUI extends JFrame implements MouseListener{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int screenWidth = 1920;
	private int screenHeight = 1080;
	
	//constructor for building the GUI
	public GUI() {
		//acess setters from the super class!!
		super.setTitle("Boys vs Girls");
		super.setSize(screenWidth,screenHeight); 
		//set main jframe layout to use a borderlayout
		//allows placing panels in north, south, east, etc.
//		super.setLayout(new BorderLayout());
//		//1)create a jPanel to section off
//		//2) add any widget you wan to the panel
//		//3) place the panel in the GUI
//		JPanel northPanel = new JPanel();
//		JLabel label = new JLabel("try clicking a button or two");
//		northPanel.add(label);
//		super.add(northPanel,BorderLayout.NORTH);
//		
//		JPanel southPanel = new JPanel();
//		JLabel southLabel = new JLabel("Coded by sean le!");
//		southPanel.add(southLabel);
//		super.add(southPanel,BorderLayout.SOUTH);
//		
//		
//		// creating borders on the sides for spacing 
//		//actually this doesnt work :(
//		JPanel eastPanel=new JPanel();
//		JLabel eastLabel=new JLabel("                     ");
//		eastPanel.add(eastLabel);
//		super.add(eastPanel,BorderLayout.EAST);
//		
//		JPanel westPanel=new JPanel();
//		JLabel westLabel=new JLabel("                     ");
//		westPanel.add(westLabel);
//		super.add(westPanel,BorderLayout.WEST);
//		
//		//call the helper method to set up the center panel
//		setupCenterPanel();
//		
//		// trying out menu stuff
//		JMenuBar menu = new JMenuBar();
//		JMenu store = new JMenu("Boy Store");
//		menu.add(store);
//		JMenuItem sigma = new JMenuItem("Sigma Boy");
//		store.add(sigma);
//		JButton button = new JButton("Click me!");
//		button.addActionListener(new ActionListener() {
//		    public void actionPerformed(ActionEvent e) {
//		        // Define the action to be performed when the button is clicked
//		        System.out.println("you clicked me!");
//		    }
//		});
//		northPanel.add(button);
//
//
//		
//		
//		
//		
//		//paints the menu
//		northPanel.add(menu);
		
		
	
		
		
		
		
		
		
		
		
		//set default behavior for the X button!
		//else it'll run after closing it which is annoying
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		super.setVisible(true);
	}
	public void paint(Graphics g) {
		super.paintComponents(g);

		
	}
	
	public void mouseReleased(MouseEvent e) {
		System.out.println("Mouse Released");
	}
	
	public void setupCenterPanel() {
		JPanel board =new JPanel();
		board.setLayout(new GridLayout(5,7));
		for(int row=0;row<5;row++) {
			for(int col=0;col<7;col++) {
				Tile fart = new Tile();
				board.add(fart);
			}
		}
		super.add(board,BorderLayout.CENTER);
		
		//use a gridlayout since the widgets will be in a grid pattern!
//		bombPanel.setLayout(new GridLayout(16,16));
//		for(int row = 0; row<16;row++) {
//			for(int col = 0; col<16;col++) {
//				Bomb daBomb=new Bomb();
//				
//				daBomb.addActionListener(new BombClickListener(daBomb));
//				
//				bombPanel.add(daBomb);
//			}
//		}
//		
//		super.add(bombPanel,BorderLayout.CENTER);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		System.out.println("CLick!");
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Click!");
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

}
