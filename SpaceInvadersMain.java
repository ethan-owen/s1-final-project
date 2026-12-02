


public class SpaceInvadersMain {
    SpaceInvaders s = new SpaceInvaders();

    public SpaceInvadersMain(){
        while (s.gamePresent()){
            s.repaint();
            waitABeat(16);
        }
    }

    

    public void waitABeat(int ms){
            try {
                  Thread.sleep(ms); //milliseconds
              } catch(Exception e){
        
         }
    }



    public static void main(String[] args) {
        new SpaceInvadersMain();
    }
        
    



}
