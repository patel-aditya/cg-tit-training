import java.util.Scanner;

public class ClockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();
        int minute = sc.nextInt();

        double angle = Math.abs(30.0 * hour - 5.5 * minute);
        
        System.out.println(Math.min(angle, 360 - angle));
    }
}
