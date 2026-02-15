
/**
 * This is Part 1 of Lab 2.  It illustrates
 * imprecision when using large numbers.
 * @author Megan Tran
 * @since 2/15/2026
 * @version v1.0
 */
public class Imprecision {
    public static void main(String[] args)  
    {
        double x, y, z;
        
        x = 12345.6789E200;
        y = 1 / x;
        z = x * y;
        
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z (x*y) is: " + z);
        System.out.println("The value of 1 - z is: " + (1 - z));
    }
}