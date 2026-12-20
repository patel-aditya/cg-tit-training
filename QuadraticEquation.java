import java.util.Scanner;
public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        if(a == 0) throw new ArithmeticException("Divisible by 0");
        double root1 = 0;
        double root2 = 0;
        int d =(b * b) - (4 * a * c);
        System.out.println("Discriminant: " + d);

        if(d < 0){
            System.out.println("Complex (No Real Roots)");
        }else if(d == 0){
            root1 = -b /(2 * a);
            root2 = -b / (2 * a);
            System.out.println("Nature: Single Repeated Root");
        }else{
            root1 = (-b + Math.sqrt(d))/ 2.0 * a;
            root2 = (-b - Math.sqrt(d)) / 2 * a;
            System.out.println("Nature: Two Real Roots");
        }
        System.out.println(root1);
        System.out.println(root2);
    }
}
