package concepts.InterviewQuestion.codingQuestion.Multithreading;

import java.util.concurrent.CyclicBarrier;

// **CyclicBarrier:** Simulate a multi-player game start where 4 players must reach
//    a "Ready" state before the game begins.
public class MultiplayerGame {
    public static void main(String[] args) {
        //Barrier for 4 players
        CyclicBarrier barrier = new CyclicBarrier(4, () -> {
            System.out.println("All players are ready . Game is starting now !");
        });
        Runnable playerTask = () -> {
            String playedName = Thread.currentThread().getName();
            System.out.println(playedName + " is joining the game...");
            try{
                //simulate prepration time
                Thread.sleep((long) (Math.random() * 2000));
                System.out.println(playedName + " is Ready and waiting ... ");
                barrier.await() ;// wait here until all 4 players arrive
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(playedName + " started Playing!");

        };
        //create 4 players
        for(int i=1;i<=4;i++){
            new Thread(playerTask, "player -" +i).start();
        }

    }
}
