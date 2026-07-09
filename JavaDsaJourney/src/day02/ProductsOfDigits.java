//Mission 50Lpa
// Prodcuts of Digits
package day02;
import java.util.Scanner;
public class ProductsOfDigits {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=scan.nextInt();
        int product=1;
        while(n!=0){
            int digit=n%10;
             product=product*digit;
             n=n/10;
        }
        System.out.println("Product of the digit is:"+product);
    }
}
