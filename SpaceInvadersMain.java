


public class SpaceInvadersMain {
    SpaceInvaders s = new SpaceInvaders();

    public SpaceInvadersMain(){
        System.out.println("----------------------");
        System.out.println("Welcome to Space Invaders!");
        waitABeat(2000);
        System.out.println("Left click on either side of the main character to move that direction");
        waitABeat(2000);
        System.out.println("Right click to shoot at the enemies!");
        waitABeat(2000);
        System.out.println("When the enemies land on the ground, you lose!");
        waitABeat(2000);
        System.out.println("Ready to start?");
        waitABeat(3000);
        System.out.println("Go!");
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
