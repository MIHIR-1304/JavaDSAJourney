// Mission 50Lpa
//Find the smallest of the digit
package day02;
import java.util.Scanner;
public class Smallest_Digit {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=scan.nextInt();
        int current_smallest=9;
        while(n!=0)
        {
            int digit=n%10;


            if(current_smallest>=digit)
            {
                current_smallest=digit;
            }
            n=n/10;
        }
        System.out.println("Smallest of the digit is="+ current_smallest);
    }
}
