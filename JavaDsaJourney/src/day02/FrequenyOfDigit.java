//Mission 50 Lpa
// Frequency of Digit
package day02;
import java.util.Scanner;
public class FrequenyOfDigit {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n= scan.nextInt();
        System.out.println("Enter the target digit:");
        int target=scan.nextInt();
        int count=0;
        while(n!=0){
            int digit=n%10;
            if(digit==target)
            {
                count++;
            }
            n=n/10;
        }
        System.out.println("Frequecy of the target digit " + target +" is: " +count );
    }
}
