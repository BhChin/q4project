import java.awt.BorderLayout;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;



public class Frame extends JPanel implements ActionListener, MouseListener, KeyListener {
	
	JButton myButton = new JButton("SHOP");
	NewWindow myWindow;
	
	int n = 1; // repeating painting variable
	int sigmas = 1;
	//timer related variable
	int seconds = 60;
	long Timer = 0;
	long ellapseTime = 0;
	long laserTime = 0;
	long susboy1LaserTime = 0;
	long anime1LaserTime = 0;
	long sigma2LaserTime = 0;
	
	
	int spawnRate = 100;
	int spawnRate2 = 250;
	int spawnRate3 = 150;
	int spawnRate4 = 200;
	
	
	long moneyTimer = 0;
	boolean money  = true;
	boolean window =false;
	int protein = 50;
	//long ellapsedSeconds = ellapseTime / 1000;
	//long secondsDisplay = ellapsedSeconds % 60;
	//long elapsedMinutes = ellapsedSeconds / 60;
	int score = 0;
	
	Font timeFont = new Font("Arial", Font.BOLD, 70);
	
	
	//score
	Font scoreFont = new Font("Arial", Font.BOLD, 25);
	//2d array for the board
	boolean fanum = false;
	int numGrandmas = 0;
	int currentGrandmas =0;
	int animes = 0;
	

	//level
	int level = 1;
	
	
	
	
	
	
	
	
	
	
	
	
	//frame width/height
	int width = 1920;
	int height = 1080;
	
	// when sigma should be drawn
	boolean sigma1Draw = false;
	boolean activeSigma1Laser = false; // when the paint method shoudl be looping through the laser arraylist to reset the x value
	boolean selectSigma=false;
	// sigma 2
	boolean sigma2Draw = false;
	boolean activeSigma2Laser = false; 
	boolean selectSigma2=false;
	//when susboy should be drawn
	boolean susboy1Draw = false;
	boolean activeSusboy1Laser = false;
	boolean selectSusboy = false;
	// when should anime boy 1 be drawn
	boolean anime1Draw = false;
	boolean activeAnime1Laser = false;
	boolean selectAnime1 = false;
	
	boolean mage1Draw = false;
	boolean selectMage1 = false;
	
	boolean arch1Draw = false;
	boolean selectArch1 = false;
	
	boolean samurai1Draw = false;
	boolean selectSamurai1 = false;
	
	boolean activeMoney = false;
	

	//Add your object declaration and instantiations here
	Background bg = new Background("background.png");
	Board board = new Board();
	sigma2 sigma2 = new sigma2("sigma.png");
	Susboy susboy1 = new Susboy("susboy.png");
	DrawAnime anime1 = new DrawAnime("anime.png");
	DrawMage mage1 = new DrawMage("mage.png");
	DrawArcher archer1 = new DrawArcher("archer.gif");
	DrawSamurai samurai1 = new DrawSamurai("samurai.png");
	
	Money weight = new Money("money.png");
	ArrayList<Laser> sigma1 = new ArrayList<Laser>();
	ArrayList<DrawGrandma> grandmas = new ArrayList<DrawGrandma>();
	ArrayList<DrawGrandma> level1 = new ArrayList<DrawGrandma>();
	ArrayList<Laser> lasers = new ArrayList<Laser>();
	ArrayList<DrawAnime> anime = new ArrayList<DrawAnime>();
	ArrayList<DrawSigma> sigma = new ArrayList<DrawSigma>();
	ArrayList<Susboy> sus = new ArrayList<Susboy>();
	ArrayList<DrawMage> mage = new ArrayList<DrawMage>();
	ArrayList<DrawArcher> arch = new ArrayList<DrawArcher>();
	ArrayList<DrawSamurai> sam = new ArrayList<DrawSamurai>();
	ArrayList<Money> cash = new ArrayList<Money>();
	
	
	
	
	
		
		

	
	
	public void paint(Graphics g) {
		super.paintComponent(g);
		
		bg.visible=true;
		bg.paint(g);
		
		
		if(sus.size()>=1) {
					for(int i = 0;i<sus.size();i++) {
						sus.get(i).paint(g);
						sus.get(i).timer+=1;
						if(sus.get(i).timer%100==0) {
							sus.get(i).lasers.add(new Laser("bullet.png"));
							sus.get(i).lasers.get(sus.get(i).lasers.size()-1).x=sus.get(i).x+158;
							sus.get(i).lasers.get(sus.get(i).lasers.size()-1).y=sus.get(i).y+88;
							
						}
		
							for(int j = 0; j<sus.get(i).lasers.size();j++) {
								sus.get(i).lasers.get(j).paint(g);
								Laser temp = sus.get(i).lasers.get(j);
								Rectangle a = new Rectangle(temp.x-10,temp.y+5,40,8);
								
								
									for(int c = 0; c<grandmas.size();c++) {
										Rectangle b = new Rectangle(grandmas.get(c).x,grandmas.get(c).y,100,100);
										if(a.intersects(b) &&grandmas.get(c).visible) {
											if(temp.damage) {
												temp.visible=false;
												grandmas.get(c).health-=100;
												temp.damage=false;
											}
										}
									
		
							
								}
							}
				}
		}
		//mage drawing
		if(mage.size()>=1) {
			for(int i = 0;i<mage.size();i++) {
				mage.get(i).paint(g);
				mage.get(i).timer+=1;
				if(mage.get(i).timer%100==0) {
					mage.get(i).lasers.add(new Laser("mageattack.png"));
					mage.get(i).lasers.get(mage.get(i).lasers.size()-1).x=mage.get(i).x+120;
					mage.get(i).lasers.get(mage.get(i).lasers.size()-1).y=mage.get(i).y+45;
					
				}

					for(int j = 0; j<mage.get(i).lasers.size();j++) {
						mage.get(i).lasers.get(j).paint(g);
						Laser temp = mage.get(i).lasers.get(j);
						Rectangle a = new Rectangle(temp.x-7,temp.y,50,19);
						
						for(int c = 0; c<grandmas.size();c++) {
							Rectangle b = new Rectangle(grandmas.get(c).x,grandmas.get(c).y,100,100);
							if(a.intersects(b) &&grandmas.get(c).visible) {
								if(temp.damage) {
									temp.visible=false;
									grandmas.get(c).health-=100;
									temp.damage=false;
									break;
								}
							}
						}

					
				}
			}
		}
		
		//anime boy painting
		if(anime.size()>=1) {
			
			for(int i = 0;i<anime.size();i++) {
				anime.get(i).paint(g);
				anime.get(i).timer+=1;
				if(anime.get(i).timer%500==0) {
					anime.get(i).lasers.add(new Laser("shuriken.png"));
					anime.get(i).lasers.get(anime.get(i).lasers.size()-1).x=anime.get(i).x+130;
					anime.get(i).lasers.get(anime.get(i).lasers.size()-1).y=anime.get(i).y+55;
					
				}

					for(int j = 0; j<anime.get(i).lasers.size();j++) {
						anime.get(i).lasers.get(j).paint(g);
						Laser temp = anime.get(i).lasers.get(j);
						Rectangle a = new Rectangle(temp.x-6,temp.y-2,35,35);
	
						for(int c = 0; c<grandmas.size();c++) {
							Rectangle b = new Rectangle(grandmas.get(c).x,grandmas.get(c).y,100,100);
							if(a.intersects(b) &&grandmas.get(c).visible) {
								if(temp.damage) {
									temp.visible=false;
									grandmas.get(c).health-=500;
									temp.damage=false;
								}
							}
						}

					
				}
			}
		}
			// sigmas
		if(sigma.size()>=1) {
			
			for(int i = 0;i<sigma.size();i++) {
				sigma.get(i).paint(g);
				sigma.get(i).timer+=1;
				if(sigma.get(i).timer%25==0) {
					sigma.get(i).lasers.add(new Laser("laser.png"));
					sigma.get(i).lasers.get(sigma.get(i).lasers.size()-1).x=sigma.get(i).x+80;
					sigma.get(i).lasers.get(sigma.get(i).lasers.size()-1).y=sigma.get(i).y+20;
				
				}

					for(int j = 0; j<sigma.get(i).lasers.size();j++) {
						sigma.get(i).lasers.get(j).paint(g);
						Laser temp = sigma.get(i).lasers.get(j);
						Rectangle a = new Rectangle(temp.x+20,temp.y+35,60,5);
					
						for(int c = 0; c<grandmas.size();c++) {
							Rectangle b = new Rectangle(grandmas.get(c).x,grandmas.get(c).y,100,100);
							if(a.intersects(b) &&grandmas.get(c).visible) {
								if(temp.damage) {
									temp.visible=false;
									grandmas.get(c).health-=100;
									temp.damage=false;
								}
							}
						}
						

					
				}
			}
		}
		
		
		
		if(arch.size()>=1) {
			
			for(int i = 0;i<arch.size();i++) {
				arch.get(i).paint(g);
				arch.get(i).timer+=1;
				if(arch.get(i).timer%200==0) {
					arch.get(i).lasers.add(new Laser("arrow.png"));
					arch.get(i).lasers.get(arch.get(i).lasers.size()-1).x=arch.get(i).x+160;
					arch.get(i).lasers.get(arch.get(i).lasers.size()-1).y=arch.get(i).y+130;
					arch.get(i).lasers.get(arch.get(i).lasers.size()-1).vx = 20;
					
					
				}

					for(int j = 0; j<arch.get(i).lasers.size();j++) {
						arch.get(i).lasers.get(j).paint(g);
						Laser temp = arch.get(i).lasers.get(j);
						Rectangle a = new Rectangle(temp.x+20,temp.y+35,60,5);
					
						for(int c = 0; c<grandmas.size();c++) {
							Rectangle b = new Rectangle(grandmas.get(c).x,grandmas.get(c).y,100,100);
							if(a.intersects(b) &&grandmas.get(c).visible) {
								if(temp.damage) {
									temp.visible=false;
									grandmas.get(c).health-=500;
									temp.damage=false;
								}
							}
						}
						

					
				}
			}
		}
		if(sam.size()>=1) {
			
			for(int i = 0;i<sam.size();i++) {
				sam.get(i).paint(g);
				sam.get(i).timer+=1;
				if(sam.get(i).timer%200==0) {
					sam.get(i).lasers.add(new Laser("tornado.png"));
					sam.get(i).lasers.get(sam.get(i).lasers.size()-1).x=sam.get(i).x+180;
					sam.get(i).lasers.get(sam.get(i).lasers.size()-1).y=sam.get(i).y+50;
					sam.get(i).lasers.get(sam.get(i).lasers.size()-1).vx = 3;
					
				}

					for(int j = 0; j<sam.get(i).lasers.size();j++) {
						sam.get(i).lasers.get(j).paint(g);
						Laser temp = sam.get(i).lasers.get(j);
						Rectangle a = new Rectangle(temp.x+20,temp.y+35,60,5);
					
						for(int c = 0; c<grandmas.size();c++) {
							Rectangle b = new Rectangle(grandmas.get(c).x,grandmas.get(c).y,100,100);
							if(a.intersects(b) &&grandmas.get(c).visible) {
								if(temp.damage) {
									temp.visible=false;
									grandmas.get(c).health-=500;
									temp.damage=false;
								}
							}
						}
						

					
				}
			}
		
		}
		
		// paints a bunch of grandmas
//		if(fanum) {
//			for(int i = currentGrandmas;i<grandmas.size();i++) {
//				grandmas.get(i).y=(175);
//			}
//			for(int i = 0;i<numGrandmas;i++) {
//				if(grandmas.get(i).health>0) {
//					grandmas.get(i).paint(g);
//				}
//				
//				
//			}
//		}

//		if(Timer%275==0) {
//			for(int i = 0; i<5;i++) {
//				grandmas.add(new DrawGrandma("grandma.png"));
//
//			}
//			numGrandmas+=5;
//			currentGrandmas=numGrandmas-5;
//
//			fanum=true;
//		}
//		
		//timer
		Timer+=1;
		if(Timer%55==0) {
			seconds--;
		}
		
//		if(seconds % 55 == 0) {
//			weight.visible = true;
//		}
		
		
		// timer display
		String temp = seconds+ "";
		String sussy = protein+"";
		g.setColor(Color.white);
		g.setFont(new Font("Arial",Font.BOLD,60));
		g.drawString(temp, 925, 100);
		g.drawString(sussy, 275, 100);
		g.drawString("Protein:", 50, 100);
		
		//level
		g.setFont(new Font("Courier", Font.BOLD, 60));
		g.drawString("Level:" + level, 1500, 100);
	
		
			

			
	
		
		
		
			for(int i = 0; i<level1.size();i++) {
				
				if(level1.get(i).health>0) {
					level1.get(i).paint(g);
	//				
				} else {
					level1.remove(i);
				}
			}
		
		//INFINITE LEVEL
		

			if(Timer%spawnRate==0) {
				int row =(int) (Math.random()*5)+1;
			
			
				grandmas.add(new DrawGrandma("grandma.png",row));
			
				int ohio = (int) (Math.random()*500)+100;
				spawnRate=ohio;
			
			}
		

			if(Timer%spawnRate2 == 0) {
				int row2 = (int)(Math.random()*5)+1;
			
				grandmas.add(new DrawSleep("sleep.png", row2));
				int ohio2 = (int) (Math.random()*500)+100;
				spawnRate2=ohio2;
			}
			
			if(Timer%spawnRate3 == 0) {
				int row3 = (int)(Math.random()*5)+1;
			
				grandmas.add(new DrawSwordG("swordg.png", row3));
				int ohio3 = (int) (Math.random()*500)+100;
				spawnRate3=ohio3;
			}
			
			if(Timer%spawnRate4 == 0) {
				int row4 = (int)(Math.random()*5)+1;
				grandmas.add(new DrawSleep("alex.png", row4));
				int ohio4 = (int) (Math.random()*500)+100;
				spawnRate4=ohio4;
			}
		
		

			for(int i = 0; i<grandmas.size();i++) {
				
				if(grandmas.get(i).health>0) {
					grandmas.get(i).paint(g);
	//				grandmas.get(i).visible=false;
				} else {
					grandmas.remove(i);
				}
			}
		
		
		// timing for money
		if(money) {
			moneyTimer++;
		}
		if(moneyTimer%200==0 && cash.get(cash.size()-1).visible == false || cash.size() == 0) {
			cash.add(new Money("money.png"));
			activeMoney = true;
		}
		if(cash.size()>=1) {
			for(int i = 0; i<cash.size();i++) {
				cash.get(i).paint(g);
			}
		}
		
		
		}
			
		
		
		
		
		
	
	
	

	
	

	
	/* update time */

	
	
	public static void main(String[] arg) {
		Frame f = new Frame();
	}
	
	public Frame() {
		
		
		myButton.addActionListener(this);
	    JFrame f = new JFrame("Boys vs Girls");
	    f.setSize(new Dimension(width, height));
	    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    // Add the button to the north position
	    f.add(myButton, BorderLayout.NORTH);
	    // Add this JPanel to the center position
	    f.add(this, BorderLayout.CENTER);
	    // Register listeners and start timer
	    f.addMouseListener(this);
	    f.addKeyListener(this);
	    Timer t = new Timer(16, this);
	    t.start();
	    // Ensure the frame is visible
	    f.setVisible(true);

		
		
        
	}
	
	
	@Override
	public void mouseClicked(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent m) {
		// TODO Auto-generated method stub
		
		
	}

	@Override
	public void mouseExited(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}
	
	

	@Override
	public void mousePressed(MouseEvent m) {
		// TODO Auto-generated method stub
		
		
		


		 // SEAN ON MONDAY fix this, this always runs even when it shouldnt
//		if(myWindow.getSigmas()&& myWindow!=null && weight.getSun() == 1) {
//				selectSigma=true;
//				myWindow.setAmountSig(0);
//				weight.setSun(-1);
//		}
//		
//		if(myWindow.getAmountSus() == 1 && myWindow!=null && weight.getSun() == 1) {
//			selectSusboy = true;
//			susboy1Draw = true;
//			System.out.println("boo");
//			myWindow.setAmountSus(0);
//			weight.setSun(-1);
//		}
//		if(myWindow.getAmountAnime() == 1 && myWindow!=null && weight.getSun() == 1) {
//			selectAnime1 = true;
//			anime1Draw = true;
//			myWindow.setAmountAnime(0);
//			weight.setSun(-1);
//		} 
		if(window) {
			
		
			if(myWindow.getSigmas() && myWindow!=null && protein>=1) {
				selectSigma=true;
				
				System.out.println("sig");
			}
			myWindow.setSigmas();
		
			if(myWindow.getAmountSus() == 1 && myWindow!=null && protein >=5) {
				selectSusboy = true;
				
				System.out.println("boo");
				myWindow.setAmountSus(2);
			}
			if(myWindow.getAmountAnime() == 1 && myWindow!=null && protein >= 2) {
				
				selectAnime1 = true;
				anime1Draw = true;
				myWindow.setAmountAnime(2);
			} 
			
			if(myWindow.getAmountMage() == 1 && myWindow != null && protein >= 3) {
				
				selectMage1 = true;
				mage1Draw = true;
				myWindow.setAmountMage(2);
			}
			
			if(myWindow.getAmountArch() == 1 && myWindow!= null && protein >= 3) {
				selectArch1 = true;
				arch1Draw = true;
				myWindow.setAmountArch(2);
			}
			if(myWindow.getAmountSam() == 1 && myWindow!= null && protein >= 3) {
				selectSamurai1 = true;
				samurai1Draw = true;
				myWindow.setAmountSam(2);
			}
			
		}
		
		if(selectSusboy) {

			
			for(int c = 0; c<5;c++) {
				for(int k=0;k<8;k++) {
					Rectangle a = new Rectangle(185+k*193, 150+c*150, 193, 150);
					Rectangle b = new Rectangle(m.getX(), m.getY()-25,1 ,1 );
					if(a.intersects(b) && board.isVacant(c,k)) {
						sus.add(new Susboy("susboy.png"));
						board.add(c, k);
						sus.get(sus.size()-1).x=200+k*193;
						sus.get(sus.size()-1).y=140+c*150;
						protein-=5;
						break;
						}
					}
				}
			selectSusboy=false;
			
				
			}
			
		if(selectSigma) {
			
			
			for(int c = 0; c<5;c++) {
				for(int k=0;k<8;k++) {
					Rectangle a = new Rectangle(185+k*193, 150+c*150, 193, 150);
					Rectangle b = new Rectangle(m.getX(), m.getY()-25,1 ,1 );
					if(a.intersects(b) && board.isVacant(c,k)) {
						sigma.add(new DrawSigma("sigma.png"));
						board.add(c, k);
						sigma.get(sigma.size()-1).x=220+k*193;
						sigma.get(sigma.size()-1).y=160+c*150;
						protein--;
						break;
						}
					}
				}
			selectSigma=false;
			
				
			}
		
		if(selectAnime1) {
			
			
			for(int c = 0; c<5;c++) {
				for(int k=0;k<8;k++) {
					Rectangle a = new Rectangle(185+k*193, 150+c*150, 193, 150);
					Rectangle b = new Rectangle(m.getX(), m.getY()-25,1 ,1 );
					if(a.intersects(b) && board.isVacant(c,k)) {
						anime.add(new DrawAnime("anime.png"));
						board.add(c, k);
						anime.get(anime.size()-1).x=190+k*193;
						anime.get(anime.size()-1).y=140+c*150;
						protein-=2;
						break;
						}
					}
				}
			selectAnime1=false;
			
				
		}
		
		if(selectMage1) {
		

			for(int c = 0; c<5;c++) {
				for(int k=0;k<8;k++) {
					Rectangle a = new Rectangle(185+k*193, 150+c*150, 193, 150);
					Rectangle b = new Rectangle(m.getX(), m.getY()-25,1 ,1 );
					if(a.intersects(b) && board.isVacant(c,k)) {
						mage.add(new DrawMage("mage.png"));
						board.add(c, k);
						mage.get(mage.size()-1).x=233+k*193;
						mage.get(mage.size()-1).y=170+c*150;
						protein-=3;
						break;
						}
					}
				}
			selectMage1=false;
			
				
		}
		
		if(selectArch1) {
			

			for(int c = 0; c<5;c++) {
				for(int k=0;k<8;k++) {
					Rectangle a = new Rectangle(185+k*193, 150+c*150, 193, 150);
					Rectangle b = new Rectangle(m.getX(), m.getY()-25,1 ,1 );
					if(a.intersects(b) && board.isVacant(c,k)) {
						arch.add(new DrawArcher("archer.gif"));
						board.add(c, k);
						arch.get(arch.size()-1).x=170+k*193;
						arch.get(arch.size()-1).y=105+c*150;
						protein-=3;
						break;
						}
					}
				}
			selectArch1=false;
			
				
		}
		
		if(selectSamurai1) {
			

			for(int c = 0; c<5;c++) {
				for(int k=0;k<8;k++) {
					Rectangle a = new Rectangle(185+k*193, 150+c*150, 193, 150);
					Rectangle b = new Rectangle(m.getX(), m.getY()-25,1 ,1 );
					if(a.intersects(b) && board.isVacant(c,k)) {
						sam.add(new DrawSamurai("samurai.png"));
						board.add(c, k);
						sam.get(sam.size()-1).x=175+k*193;
						sam.get(sam.size()-1).y=120+c*150;
						protein-=3;
						break;
						}
					}
				}
			selectSamurai1=false;
			
				
		}
		
		
		
		Rectangle f = new Rectangle(m.getX(), m.getY()-25,1 ,1 ); // this collision doesn't work for some reason
		if(activeMoney) {
			for(int i = 0; i<cash.size();i++) {
				int sig = cash.size()-1;
				Rectangle g = new Rectangle(cash.get(sig).x, cash.get(sig).y,500,500);
				if(f.intersects(g) && (cash.get(sig).visible = true)) {
					cash.get(sig).visible = false;
					protein++;
					activeMoney=false;
					break;
				}
			}
			
		}
		
		
		}
	
	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		if(arg0.getSource() == myButton) {
			
			myButton.setEnabled(false);
			window = true;
			myWindow = new NewWindow(this);
			myWindow.getContentPane().setBackground(new Color(125,3,50));
			
		}
		repaint();
	}

		 // is the sigma button being clicked?
//		Rectangle a = new Rectangle(m.getX(), m.getY()-25,1 ,1 );
//		Rectangle b = new Rectangle(900,50,50,50);
//		Rectangle c = new Rectangle(1000,50,50,50);
		
//		if(a.intersects(b)) {
//			System.out.println("Ligma");
//			selectSigma=true;
//			
//		}
//		if(a.intersects(c)) {
//			System.out.println("skib");
//			selectanime1=true;
//		}	
			
			
		
		

		
		

	

	@Override
	public void mouseReleased(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}


	public void enableButton() {
		myButton.setEnabled(true);
	}

	@Override
	public void keyPressed(KeyEvent arg0) {
		// TODO Auto-generated method stub
		System.out.println(arg0.getKeyCode());
		
		
	}

	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}









	

}
