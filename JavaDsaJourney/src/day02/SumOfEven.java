//Mission 50lpa
//Sum of Even Numbers
package day02;

import java.util.Scanner;

public class SumOfEven {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n= scan.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            if(i%2==0)
            {
                sum=sum+i;
            }
        }
        System.out.println("Sum of even numbers is:"+sum);
    }
}
