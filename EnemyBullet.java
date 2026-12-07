public class EnemyBullet {
    private int x;
    private int y;

    public EnemyBullet(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void moveBullet(){
        y+=2;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}
