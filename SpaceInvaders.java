
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class SpaceInvaders extends JPanel implements MouseListener, MouseMotionListener {

	
    Shooter s = new Shooter(150, 200);
	private int numEnemies = 7;
	Random r = new Random();



	ArrayList<ShooterBullet> sb = new ArrayList<ShooterBullet>();
	ArrayList<Enemy> e = new ArrayList<Enemy>();

	



	private int currentGame = 1;
	private int characterWidth = 16;
	private int bulletWidth = 2;
	private int xClick = -10;
	private int score = 0;
    
    public SpaceInvaders () {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (300, 300);
        myFrame.add (this);
        myFrame.setVisible (true);
                
        addMouseListener (this);
		addMouseMotionListener(this); 

		int i3 = 0;
		while (i3 < numEnemies){
			Enemy en = new Enemy(20 + (40*i3), 20);
			e.add(en);
			i3++;
		}

		

		

        
    }

	public void paintComponent(Graphics g){
		// Graphics2D g2d = (Graphics2D) g;
		// painting background
		g.setColor(Color.black);
		g.fillRect(0,0,300,300);
		g.setColor(Color.green);
		g.fillRect(0,170,300,130);

		if (sb.size()>0){
			if (e.size()>0){
				int b1 = 0;
				while (b1<sb.size()){
					int i2 = 0;
					while(i2<e.size()){
						//System.out.println(sb.get(b1).getX() + " : " +sb.get(b1).getY() + " -- " + e.get(i2).getX() + " : "  + e.get(i2).getY());
						if(e.get(i2).hitbox(sb.get(b1).getX(), sb.get(b1).getY())){
							e.remove(i2);
							score += 5;
							System.out.println("Hit!");
						}
						i2++;
					}
					b1++;
				}
			}
			
			int i1 = 0;
			while (i1<sb.size()){
				g.setColor(Color.red);
				g.fillRect(sb.get(i1).getX()+(characterWidth/2)-(bulletWidth/2), sb.get(i1).getY(), 2, 5);
				sb.get(i1).moveBullet();
				if((sb.get(i1).getY()<0)){
					sb.remove(i1);
				}
				i1++;
			}

			
			


		}
		g.setColor(Color.orange);
		g.fillRect(s.getX(), s.getY(), characterWidth, 25);

		if (e.size()>0){
			int z = 0;
			while (z<e.size()){
				e.get(z).draw(g);
				if(r.nextInt(1000)==1){
					e.get(z).fall();
				}
				z++;
			}
		}
		
		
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
			System.out.println("Game Over! Your final score was: " + score);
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
