import java.util.Scanner;
public class  Main7{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int product=1;
        
        if(n==0){
            product=1;

        }
        else{
            while(n>0){
                int digit=n%10;
                product=product*digit;
                n=n/10;
            }

        }
            


        
        System.out.println("product of digits "+product);

    }
}
