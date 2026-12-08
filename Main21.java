import java.util.Scanner;

public class Main21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int count = 0;
        while (number > 0) {
            number /= 5;
            count++;
        }

        System.out.println("Number of divisions: " + count);

        sc.close();
    }
}
