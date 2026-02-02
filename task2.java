import java.util.Scanner;
public class task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What's the length of one side?");
        double a = scanner.nextDouble();
        System.out.println("Area: " + a * a);
        System.out.println("Perimeter: " + 4 * a);
        System.out.println("Diagonal: " + Math.sqrt(2) * a);
    }
}
