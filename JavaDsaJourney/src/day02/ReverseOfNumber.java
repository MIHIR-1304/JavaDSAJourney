package day02;

import java.util.Scanner;

// Mission 50Lpa
// Reverse of a Number
public class ReverseOfNumber {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n= scan.nextInt();
        int reverse=0;
        while(n!=0){
            int digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
        }
        System.out.println("Reverse of a number is:"+reverse);
    }
}
