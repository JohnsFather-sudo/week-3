import java.util.Scanner;
public class scan
{
    public static void main(String[] args)
    {
        Scanner First = new Scanner(System.in);
        int a,b;
        System.out.println("enter first number");
        a = First.nextInt();
        First.nextLine();
        Scanner Second = new Scanner(System.in);
        System.out.println("enter second number");
        b = Second.nextInt();
        Second.nextLine();
        String max=(a>b)?"Yes":"No";
        System.out.println("Is First Number greater than Second Number: " +max);
        String min=(a<b)?"Yes":"No";
        System.out.println("Is First Number less than Second Number:" +min);
        
    
        
        
        
        
    }
}