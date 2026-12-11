
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class SpaceInvaders extends JPanel implements MouseListener, MouseMotionListener, KeyListener {

	
    Shooter s = new Shooter(300, 400);
	private int numEnemiesFirst = 7;
	//private int numEnemiesSecond = 7;
	Random r = new Random();



	ArrayList<ShooterBullet> sb = new ArrayList<ShooterBullet>();
	ArrayList<Enemy> e = new ArrayList<Enemy>();
	ArrayList<EnemyBullet> eb = new ArrayList<>();

	



	private int currentGame = 0;
	private int characterWidth = 32;
	private int bulletWidth = 4;
	private int score = 0;
	private int cutScene = 0;

	
    
    public SpaceInvaders () {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (600, 600);
        myFrame.add (this);
        myFrame.setVisible (true);

		addKeyListener(this);
                
        addMouseListener (this);
		addMouseMotionListener(this); 

		

		int i3 = 0;
		while (i3 < numEnemiesFirst){
			Enemy en = new Enemy(40 + (80*i3), 40);
			e.add(en);
			i3++;
		}

		

		

        
    }

	public void paintComponent(Graphics g){
		// Graphics2D g2d = (Graphics2D) g;
		// painting background
		g.setColor(Color.black);
		g.fillRect(0,0,600,600);
		g.setColor(Color.green);
		g.fillRect(0,340,600,260);

		if (sb.size()>0){
			if (e.size()>0){
				int b1 = 0;
				while (b1<sb.size()){
					int i2 = 0;
					while(i2<e.size()){
						//System.out.println(sb.get(b1).getX() + " : " +sb.get(b1).getY() + " -- " + e.get(i2).getX() + " : "  + e.get(i2).getY());
						if(e.get(i2).hitbox(sb.get(b1).getX()+2, sb.get(b1).getY())){
							e.remove(i2);
							score += 5;
							//System.out.println("Hit!");
						}
						i2++;
					}
					b1++;
				}
			} else{
				System.out.println("Game Over! Your score was: " + score);
				currentGame = 0;
			}
			int i1 = 0;
			while (i1<sb.size()){
				g.setColor(Color.red);
				g.fillRect(sb.get(i1).getX()+(characterWidth/2)-(bulletWidth/2), sb.get(i1).getY(), 4, 10);
				sb.get(i1).moveBullet();
				if((sb.get(i1).getY()<0)){
					sb.remove(i1);
				}
				i1++;
			}

			
			


		}
		g.setColor(Color.magenta);
		g.fillRect(s.getX(), s.getY(), characterWidth, 50);

		if (e.size()>0){
			int z = 0;
			while (z<e.size()){
				e.get(z).draw(g);
				if(r.nextInt(300)==1){
					e.get(z).fall();
					if(e.get(z).getY()>=340){
						System.out.println("Game Over! Your final score was " + score);
						currentGame = 0;
						
					}
				}
				if(sb.size()>0){
					if(r.nextInt(280)==1){
						e.get(z).fall();
						if(e.get(z).getY()>=340){
							System.out.println("Game Over! Your final score was " + score);
							currentGame = 0;	
						}
					}
				}
				if(e.size()==1){
					if(r.nextInt(50)==1)	{
						e.get(z).fall();
						if(e.get(z).getY()>=340){
							System.out.println("Game Over! Your final score was " + score);
							currentGame = 0;
						
						}
					}
				}
				if(r.nextInt(350)==1){
					EnemyBullet b = new EnemyBullet(e.get(z).getX()+10,e.get(z).getY()+20);
					eb.add(b);
				}
				if(sb.size()>0){
					if(r.nextInt(200)==1){
					EnemyBullet b = new EnemyBullet(e.get(z).getX()+10,e.get(z).getY()+20);
					eb.add(b);
					}
				}
				if(sb.size()>0 && e.size()==1){
					if(r.nextInt(150)==1){
					EnemyBullet b = new EnemyBullet(e.get(z).getX()+10,e.get(z).getY()+20);
					eb.add(b);
					}
				}
			
				z++;
			}
		}
		
		if(eb.size()>0){
			int p = 0;
			while(p<eb.size()){
				g.setColor(Color.pink);
				g.fillOval(eb.get(p).getX(), eb.get(p).getY(), 14,14);
				eb.get(p).moveBullet();
				if(s.hitbox(eb.get(p).getX(), eb.get(p).getY())){
					System.out.println("Game Over! Your final score was: " + score);
					currentGame = 0;
				}

				if(eb.get(p).getY()>600){
					eb.remove(p);
					score ++;
				}

				p++;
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

	public void keyPressed (KeyEvent event){
		if (event.getKeyCode() == KeyEvent.VK_A){
			s.moveLeft();
		}
		if (event.getKeyCode() == KeyEvent.VK_D){
			s.moveRight();
		}
	}

	public void keyReleased(KeyEvent event){

	}

	public void keyTyped(KeyEvent event){

	}
	
	public void mousePressed (MouseEvent event) {
        
		requestFocusInWindow();
		if (event.getButton() == MouseEvent.BUTTON1){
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

		if (event.getButton() == MouseEvent.BUTTON3){
			if(cutScene<5){
				cutScene++;
			}
			if (cutScene==1){
                System.out.println("A and D to move.");
            }
            if (cutScene==2){
                System.out.println("Click to shoot at the enemies!");
            }
            if (cutScene==3){
                System.out.println("When the enemies land on the ground, you lose!");
            }   
            if (cutScene==4){ 
                System.out.println("Ready to start?");
            }
			if (cutScene==5){
				currentGame = 1;
			}
		}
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
