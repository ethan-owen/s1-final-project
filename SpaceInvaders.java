
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SpaceInvaders extends JPanel implements MouseListener, MouseMotionListener {

	
    Shooter s = new Shooter(150, 200);
	private int numEnemies = 1;


	ArrayList<ShooterBullet> sb = new ArrayList<ShooterBullet>();
	ArrayList<Enemy> e = new ArrayList<Enemy>();

	



	private int currentGame = 1;
	private int characterWidth = 16;
	private int bulletWidth = 2;
	private int xClick = -10;
    
    public SpaceInvaders () {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (300, 300);
        myFrame.add (this);
        myFrame.setVisible (true);
                
        addMouseListener (this);
		addMouseMotionListener(this); 

		while (numEnemies > 0){
			Enemy en = new Enemy(20, 20);
			e.add(en);
			numEnemies -=1;
		}

		

		

        
    }

	public void paintComponent(Graphics g){
		// Graphics2D g2d = (Graphics2D) g;
		if (sb.size()>0){
			
			int i = 0;
			while (i<sb.size()){
				g.setColor(Color.red);
				g.fillRect(sb.get(i).getX()+(characterWidth/2)-(bulletWidth/2), sb.get(i).getY(), 2, 5);
				sb.get(i).moveBullet();
				if(sb.get(i).getY()<0){
					sb.remove(i);
				}
				i++;
			}
		}
		g.setColor(Color.black);
		g.fillRect(s.getX(), s.getY(), characterWidth, 25);
		
		
	}

	public void mouseDragged(MouseEvent event){

	}

	public void mouseMoved(MouseEvent event){
		
	}
    
    public void mouseClicked (MouseEvent event) {
        
	}
	
	public void mouseReleased (MouseEvent event) {
	}
	
	public void mousePressed (MouseEvent event) {
        
		if (event.getButton() == MouseEvent.BUTTON1) {
        	xClick = event.getX();
			if (s.getX() > xClick){
            	s.moveLeft();
				//System.out.println("left");
        	} else {
            	s.moveRight();
				//System.out.println("right");
    		}
		}


		if (event.getButton() == MouseEvent.BUTTON3){
			//System.out.println("Fire!");
			if (!(bulletPresent())){
				ShooterBullet b = new ShooterBullet(s.getX(), s.getY());
				sb.add(b);
			}
		}


		if (event.getButton() == MouseEvent.BUTTON2){
			//System.out.println("Game Over!");
			currentGame = 0;
		}
		//repaint();
	}
	
	public void mouseEntered (MouseEvent event) {
	}
	
	public void mouseExited (MouseEvent event) {
	}

	public boolean bulletPresent(){
		if (sb.size()>0){
			return true;
		}
		return false;
	}

	public boolean gamePresent(){
		if (currentGame == 1){
			return true;
		} else {
			return false;
		}
	}

	


}
