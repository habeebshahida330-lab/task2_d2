import java.util.Scanner;

public class Main20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int power = 1;
        while (power <= n) {
            System.out.println(power);
            power *= 2;
        }

        sc.close();
    }
}
