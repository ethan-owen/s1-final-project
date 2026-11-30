public class Shooter {
    private int x;
    private int y;

    public Shooter(int x, int y){
        this.x = x;
        this.y = y;
    }


    public void moveLeft(){
        x -= 10;
    }

    public void moveRight(){
        x +=10;
    } 

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}
