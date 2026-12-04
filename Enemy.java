import java.awt.Color;
import java.awt.Graphics;

public class Enemy {
    private int x;
    private int y;
    private double movement = 0;
    private boolean mShrink;

    public Enemy(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void move(){
        x+=(int)(movement); 
    }

    public void calculateMovement(){
		if(mShrink){
			movement-=0.1;
			if(movement < -1){
				mShrink = false;
			}
		} else {
			movement+=0.1;
			if(movement > 1){
				mShrink = true;
			}
		}
    }

    public void fall(){
        y+=10;
    }

    public void draw(Graphics g){
        g.setColor(Color.blue);
        g.fillOval(this.x, this.y, 20, 20);
    }

    public boolean hitbox(int bX, int bY){
        if((x<=bX && bX<=x+20)&&(y<=bY && bY<=y+20)){
            return true;
        }
        return false;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}
