import java.util.*;
public class switchpro {
    public static void main (String args []){
        Scanner SC = new Scanner ( System.in);
        int button = SC.nextInt();
        switch(button){
            case 1 :
            System.out.println("helo");
            break;
            case 2 :
            System.out.println(" namaste ");
            break;
            case 3 :
            System.out.println("bonjour");
            break;
            default:
            System.out.println("invalid");
        }


    }
    
}
