import java.util.Scanner;

/**
 * TrainArrivalTime
 */
public class TrainArrivalTime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60 + minute) + duration;
        int days = totalMinutes / 1440;
        int arrivalHour =  (totalMinutes % 1440) / 60;
        int arrivalMinute = totalMinutes % 60;
        System.out.printf("Arrival Time: %02d:%02d" , arrivalHour,arrivalMinute);
        if(days == 0){
            System.out.println("Same Day");
        }else{
            System.out.println("(+" + days + " days)");
        }

    }
}