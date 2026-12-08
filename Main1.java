import java.util.Scanner;
public class  Main1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a numbers:");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int sum=num1+num2;
        System.out.println("first Number:"+num1);
        System.out.println("second Number:"+num2);
        System.out.println("Sum:"+sum);

    }
}