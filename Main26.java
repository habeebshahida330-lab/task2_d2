import java.util.Scanner;

public class Main26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] first = new int[n];
        int[] second = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            first[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            second[i] = first[i];
        }

        System.out.println("Copied array:");
        for (int i = 0; i < n; i++) {
            System.out.print(second[i] + " ");
        }

        sc.close();
    }
}
