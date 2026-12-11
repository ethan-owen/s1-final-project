


public class SpaceInvadersMain {
    SpaceInvaders s = new SpaceInvaders();
    

    public SpaceInvadersMain(){
        System.out.println("----------------------");
        System.out.println("Welcome to Space Invaders! Right click to progress through the instructions.");
        while (!s.gamePresent()){
            waitABeat(16);
        } 
        while (s.gamePresent()){
                s.repaint();
                waitABeat(16);
        }
        waitABeat(2000);
        System.exit(0);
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


