package day02;

import java.util.Scanner;

//Mission 50LPA
public class PalindromeNumber {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n= scan.nextInt();
        int original=n;
        int reverse=0;
        while(n!=0)
        {
            int digits=n%10;
            reverse=reverse*10+digits;
            n=n/10;
        }
        if(reverse==original)
        {
            System.out.println(original + "  is Palindrome Number!!!");
        }
        else
        {
            System.out.println( original + " is Not a Palindrome number");
        }
    }
}
