import java.awt.Color;
import java.awt.Graphics;

public class Enemy {
    private int x;
    private int y;

    public Enemy(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void fall(){
        y+=20;
    }

    public void draw(Graphics g){
        g.setColor(Color.blue);
        g.fillOval(this.x, this.y, 40, 40);
    }

    public boolean hitbox(int bX, int bY){
        if((x<=bX && bX<=x+40)&&(y<=bY && bY<=y+40)){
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
