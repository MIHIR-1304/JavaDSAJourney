//Mission 50Lpa
//Count of Digits
package day02;
import java.util.Scanner;
public class CountDigit {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number to count the digit:");
        int n=scan.nextInt();
        int count=0;
        while(n!=0)
        {
            n=n/10;
            count++;
        }
        System.out.println(count);
    }
}
