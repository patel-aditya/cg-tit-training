import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String isPeakSeason = sc.next();
        String isWeekend = sc.next();
        String breakfast = sc.next();
        double nightlyRate = 0;
        switch(room){
            case 'S':
                nightlyRate = 2500;
                break;
            case 'D':
                nightlyRate = 4000;
                break;
            case 'U':
                nightlyRate = 7000;
                break;
        }
        if(isPeakSeason.toLowerCase().equals("yes")) nightlyRate += nightlyRate * 0.25;
        if(isWeekend.toLowerCase().equals("yes")) nightlyRate += 500;
        if(breakfast.equals("yes")) nightlyRate += 350;
        System.out.println("Nightly Rate: " + nightlyRate);
        System.out.println(nights + "-Night Total: Rs " + (nightlyRate * nights));
    }

}
