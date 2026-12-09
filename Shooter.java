public class Shooter {
    private int x;
    private int y;

    public Shooter(int x, int y){
        this.x = x;
        this.y = y;
    }


    public void moveLeft(){
        x -= 20;
    }

    public void moveRight(){
        x +=20;
    } 

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public boolean hitbox(int bX, int bY){
        if((x<=bX && bX<=x+32)&&(y<=bY && bY<=y+50)){
            return true;
        }
        return false;
    }
}
