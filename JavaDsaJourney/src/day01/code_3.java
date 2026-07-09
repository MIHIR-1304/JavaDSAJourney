// print the table of any number
import java.util.Scanner;
public class code_3 {
    static void main() {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=scan.nextInt();
        for(int i=1;i<=10;i++)
        {
            System.out.println(n + " x " + i + " = " + n*i);
        }
    }
}
