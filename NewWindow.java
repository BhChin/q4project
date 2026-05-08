
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class NewWindow extends JFrame implements ActionListener {

	private int amountSig;
	private int amountSus;
	private int amountAnime;
	private int amountMage;
	private int amountArch;
	private int amountSam;
	boolean sigmas = false;
	
    JLabel label = new JLabel("Hello!");
    JButton sigma = new JButton("Sigma");
    JButton sus = new JButton("Sus");
    JButton anime = new JButton("Anime");
    JButton mage = new JButton("Mage");
    JButton arch = new JButton("Archer");
    JButton sam = new JButton("Samurai");
    
    Frame frame;
    
    NewWindow(Frame frame) {
        this.frame = frame;
        
        initializeWindow();
    }

    private void initializeWindow() {
    	
    	
        sigma.setBounds(50, 160, 100, 40);
        sigma.setFocusable(false);
        sigma.addActionListener(this);
        add(sigma);
        
        sus.setBounds(150, 160, 100, 40);
        sus.setFocusable(false);
        sus.addActionListener(this);
        add(sus);
        
        anime.setBounds(250,160,100,40);
        anime.setFocusable(false);
        anime.addActionListener(this);
        add(anime);
        
        mage.setBounds(50, 200, 100, 40);
        mage.setFocusable(false);
        mage.addActionListener(this);
        add(mage);
        
        arch.setBounds(150, 200, 100, 40);
        arch.setFocusable(false);
        arch.addActionListener(this);
        add(arch);
        
        sam.setBounds(250,200,100,40);
        sam.setFocusable(false);
        sam.addActionListener(this);
        add(sam);

        label.setBounds(0, 0, 100, 50);
        label.setFont(new Font(null, Font.PLAIN, 25));
        add(label);
        
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setSize(420, 420);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
    	if(e.getSource() == sigma) {
    		sigmas=true;
    		dispose();
    		
    	}
    	
    	if(e.getSource() == sus) {
    		amountSus++;
    		dispose();
    	}
    	
    	if(e.getSource()==anime) {
    		amountAnime++;
    		dispose();
    	}
    	
    	if(e.getSource() == mage) {
    		amountMage++;
    		dispose();
    	}
    	
    	if(e.getSource() == arch) {
    		amountArch++;
    		dispose();
    	}
    	
    	if(e.getSource() == sam) {
    		amountSam++;
    		dispose();
    	}
    }

    @Override
    public void dispose() {
        super.dispose();
        frame.enableButton();
    }
    
    
    
    public int getAmountSig() {
    	return amountSig;
    }
    
    public void setAmountSig(int x) {
    	amountSig=x;
    }
    
    public int getAmountSus() {
    	return amountSus;
    }
    
    public void setAmountSus(int x) {
    	amountSus = x;
    }
    
    public int getAmountAnime() {
    	return amountAnime;
    }
    public void setAmountAnime(int x) {
    	amountAnime=x;
    }
    public boolean getSigmas() {
    	return sigmas;
    }
    public void setSigmas() {
    	sigmas=false;
    }
    public int getAmountMage() {
    	return amountMage;
    }
    public void setAmountMage(int x) {
    	amountMage = x;
    }
    
    public int getAmountArch() {
    	return amountArch;
    }
    
    public void setAmountArch(int x) {
    	amountArch = x;
    }
    
    public int getAmountSam() {
    	return amountSam;
    }
    public void setAmountSam(int x) {
    	amountSam = x;
    }
    
    
    
}


