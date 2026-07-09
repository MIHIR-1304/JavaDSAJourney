package day02;
import java.util.Scanner;
public class LargestDigit {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n= scan.nextInt();
        int big=0;
        while(n!=0)
        {
            int digit=n%10;
            if(digit>big)
            {
                big=digit;
            }
            n=n/10;
        }
        System.out.println("Largest of the Digit is:" + big);
    }
}
