import java.util.Scanner;



public class Selfquestionpractice {
public static void main ( String [] args ){

  

    System.out.println("enter the number ");

    Scanner SC = new Scanner ( System.in);
       int n = SC.nextInt();
    if (n >=0 && n<3){
        for( n=0 ; n<=3 ;n++){
        String [] num = { "one ", " two ", "three"};
        System.out.println(num[n]);}

    }
    else if ( n >=4 && n % 2 == 0 ){
        System.out.println("EVEN");
    }
    else
    System.out.println("ODD");

}
  


    
    
}
