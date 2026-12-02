public class ShooterBullet {
    private int x;
    private int y;

    public ShooterBullet(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void moveBullet(){
        y-=2;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}
