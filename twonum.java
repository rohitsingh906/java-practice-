import java .util.*;
public class twonum {
    public static void main (String args []){
        Scanner SC = new Scanner (System.in);
        int a = SC.nextInt ();
        int b = SC .nextInt();
        if ( a == b ){
            System.out.println("equal");
        }
        else if (a > b ){
            System.out.println(" greater than ");
        }
        else {
            System.out.println(" less than ");
        }
    }
    
}
