import java.util.Scanner;

public class Main24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int power = 1;
        while (power <= n / 2) {
            power *= 2;
        }

        System.out.println("Largest power of 2: " + power);

        sc.close();
    }
}
