import java.util.Scanner;
public class average
{
    public static void main(String[] args)
    {
        Double l,b,h,z,k;
        Scanner First = new Scanner (System.in);
        System.out.println("Enter the first");
        l = First.nextDouble();
        First.nextLine();
        Scanner Second = new Scanner (System.in);
        System.out.println("Enter the second");
        b = Second.nextDouble();
        Second.nextLine();
        Scanner Thrid = new Scanner (System.in);
        System.out.println("Enter the third");
        h = Thrid.nextDouble();
        Thrid.nextLine();
        z= l+b+h;
        k= z/3;
        
        System.out.println("The area of the four wall are:  " +k);
       
    
        
        
        
        
    }
}