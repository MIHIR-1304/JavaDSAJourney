// find the sum of n natural numbers
import java.util.Scanner;
public class code_4 {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the nth number:");
        int n=scan.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+i;
        }
        System.out.println("Sum of n natural number is :" + sum);
    }
}
