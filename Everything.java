import java.util.Scanner;
public class Everything
{
    public static void main(String[] args)
    {
        int a,b;
        Scanner First = new Scanner (System.in);
        System.out.println("Enter the First Number");
        a = First.nextInt();
        First.nextLine();
        Scanner Second = new Scanner (System.in);
        System.out.println("Enter the Second Number");
        b = Second.nextInt();
        Second.nextLine();
        int z = a+b;
        int x = a-b;
        int c = a*b;
        int v = a/b;// division
        int n = a%b;// remainder
        System.out.println("Sum of the numbers are: " +z);
        System.out.println("Sub of the numbers are: " +x);
        System.out.println("Multiple of the numbers are: " +c);
        System.out.println("Divison of the numbers are: " +v);
        System.out.println("Remainder of the numbers are: " +n);
    
        
        
        
        
    }
}