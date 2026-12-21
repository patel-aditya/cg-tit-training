import java.util.Scanner;

public class ScoreHonorConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[3];
        for(int i= 0; i< 3; i++){
            marks[i] = sc.nextInt();
        }

        int totalMarks = 0;
        for(int m: marks){
            totalMarks += m;
        }

        double percentage = totalMarks / 3.0;

        double score = percentage / 10.0;

        System.out.println("percentage : " + percentage);
        System.out.println("score : " + score);

        System.out.print("Honor Standing : ");
        if(score < 4.0 || marks[0] < 40 || marks[1] < 40 && marks[2] < 40){
            System.out.println("Fail");
        }else if(score <= 8.5 && marks[0] >= 50 && marks[1] >= 50 && marks[2] >= 50){
            System.out.println("First Division and Distinction");
        }
        else if(score >= 6.0){
            System.out.println("First Division");
        }else if(score >= 4.0){
            System.out.println("Pass");
        }

    }
}
