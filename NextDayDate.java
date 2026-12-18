import java.time.LocalDate;
import java.util.Scanner;

public class NextDayDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int date = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        LocalDate d = LocalDate.of(year, month, date);
        LocalDate nDate = d.plusDays(1);

        System.out.println(nDate);
        
    }
}
