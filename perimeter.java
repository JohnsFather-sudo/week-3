import java.util.Scanner;
public class perimeter
{
    public static void main(String[] args)
    {
        int l,b;
        Scanner First = new Scanner (System.in);
        System.out.println("Enter the Lenght Number");
        l = First.nextInt();
        First.nextLine();
        Scanner Second = new Scanner (System.in);
        System.out.println("Enter the Breadth");
        b = Second.nextInt();
        Second.nextLine();
        int z = l+b;
        int p = 2*z;
        System.out.println("The perimeter of the rectangle is:  " +p);
       
    
        
        
        
        
    }
}