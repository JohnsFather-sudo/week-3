import java.util.Scanner;
public class area
{
    public static void main(String[] args)
    {
        int l,b,h;
        Scanner First = new Scanner (System.in);
        System.out.println("Enter the length");
        l = First.nextInt();
        First.nextLine();
        Scanner Second = new Scanner (System.in);
        System.out.println("Enter the breadth");
        b = Second.nextInt();
        Second.nextLine();
        Scanner Thrid = new Scanner (System.in);
        System.out.println("Enter the height");
        h = Thrid.nextInt();
        Thrid.nextLine();
        int z = l+b;
        int p = 2*z;
        int a = h*p;
        System.out.println("The area of the four wall are:  " +a);
       
    
        
        
        
        
    }
}