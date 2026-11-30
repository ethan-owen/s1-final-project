
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class SpaceInvaders extends JPanel implements MouseListener, MouseMotionListener {

	private int xClick = -10;
	private int yClick = -10;
    Shooter s = new Shooter(150, 200);
    
    public SpaceInvaders () {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (300, 300);
        myFrame.add (this);
        myFrame.setVisible (true);
                
        addMouseListener (this);
		addMouseMotionListener(this); 
        
    }

	public void paintComponent(Graphics g){
		Graphics2D g2d = (Graphics2D) g;
		g.fillRect(s.getX(), s.getY(), 15, 25);
		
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
        xClick = event.getX();
		if (s.getX() > xClick){
            s.moveLeft();
        } else {
            s.moveRight();
        }
        repaint();
	}
	
	public void mouseEntered (MouseEvent event) {
	}
	
	public void mouseExited (MouseEvent event) {
	}

}
