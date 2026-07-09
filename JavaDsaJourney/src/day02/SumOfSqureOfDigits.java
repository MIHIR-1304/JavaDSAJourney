//Mission 50lpa
package day02;
import java.util.Scanner;
public class SumOfSqureOfDigits {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=scan.nextInt();
        int sum=0;
        while(n!=0){
            int digit=n%10;
            sum=sum+digit*digit;
            n=n/10;
        }
        System.out.println("Sum of Square of Digits is:"+sum);
    }
}
