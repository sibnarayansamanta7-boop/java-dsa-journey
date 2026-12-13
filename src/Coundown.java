import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Coundown {
    public static void main(String[] args){

        Timer timer = new Timer();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number when from you want to count down  ");
        int numbe = scanner.nextInt();

        TimerTask task = new TimerTask() {
            int count = numbe;
            @Override
            public void run() {
                System.out.println(count);

                   if (count == 0) {

                       System.out.println("Happy New Year");

                       timer.cancel();
                   }
                   count--;
            }
        };
        timer.scheduleAtFixedRate(task, 0, 1000);


    }
}
