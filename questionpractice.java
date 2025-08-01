// import java.util.*;
// public class questionpractice {
//     public static void main ( String args []){
//         Scanner SC = new Scanner ( System.in);
//         int l = SC.nextInt ();
//         int g = SC.nextInt();
// //         double t = (2 * 3.14);
// //         double m = (l/g)^1/2 ;
// //              double z = t  * m ;
// //         System.out.println(z);


// //     }
    
// // }



// import java.util.*;
// public class questionpractice{
//     public static void main ( String args []){
//         Scanner Sc = new Scanner (System.in);

//    int price =Sc.nextInt();
//    double afterdiscount =  price - (price / 10);
//    double aftergst = afterdiscount + ( afterdiscount * 0.06);
//    System.out.println(aftergst);



//     }
// }




// import java.util.*;
// public class questionpractice{
//     public static void main ( String args []){
//         Scanner Sc = new Scanner (System.in);
//         int price = Sc.nextInt();
//         double dis30 = price - ( price * 0.03) ;
//         double consecutive20dis = price - (price * 0.02);
//         double consecutive10dis = consecutive20dis - ( consecutive20dis * 0.01);


//         System.out.println(dis30);
//         System.out.println(consecutive10dis);


//         if (dis30 > consecutive10dis){
//             System.out.println("dis30 is greter discount providing ");
//         }
//         else if (dis30 == consecutive10dis){
//             System.out.println("eqaul discount ");

//         }
//         else
//         System.out.println("consecutive 10 and 20 are providing more discount ");
//         }
// }











// import java.util.*;
// import java.lang.Math; 
// public class questionpractice{
//     public static void main ( String args []){
//         Scanner SC = new Scanner (System.in);
//         System.out.println("enter p ");
//         int p = SC.nextInt();
//         System.out.println("enter r ");
//         double  r= SC.nextdouble();
//         System.out.println("enter time ");
//         int n = SC.nextInt();
//          double comint=  ( 1 + ( r /100));
//          double cp =Math.pow( comint , n );
//                   System.out.println(cp);
      

//          double com = (p * cp ) - p  ;
//         //  double c = com - p ;

//         System.out.println(com);



        
        
//     }
// }










// import java.util.*;
// public class questionpractice{
//     public static void main ( String args []){
//         Scanner Sc = new Scanner (System.in);
//         int age = Sc.nextInt ();
//         if ( age > 18 ){
//             System.out.println(" eleigibek for voyr");
//         }
//         else if ( age == 18 ){
//             System.out.println(" just your age is 18  so you cant ");
//         }
//         else 
//         System.out.println(" not eligible ");




        
//     }
// }








// import java.util.*;
// public class questionpractice{
//     public static void main ( String args []){
//         Scanner Sc = new Scanner (System.in);
//         int totalshare = 3000;
//         int anvalue = 2000;
//         int nominal = 10;
//         int div=10;

//         int noofshare = (anvalue *100 ) / ( nominal * div) ;
//         System.out.println(noofshare);
//          System.out.println("total more purcyased ");
//          int more = 3000 - noofshare ;
//          System.out.println(more);
        
//     }
// }














// // import java.util.*;
// // public class questionpractice{
// //     public static void main ( String args []){
// //         Scanner SC = new Scanner (System.in);
// //         System.out .println("enter any number ");
// //         int n = SC.nextInt();
// //         if ( n > 0 ){
// //             System.out.println("num is +ve ");
            
// //         }
// //          else if ( n == 0 ){
// //             System.out.println("neither say +ve or -ve ");

// //          }
// //         else 
// //         System.out.println("-ve num");






        
// //     }
// // }







// import java.util.*;
// public class questionpractice{
//     public static void main ( String args []){
//         Scanner SC = new Scanner (System.in);
//         System.out.println("Enter numbers :");
//         int a = SC.nextInt();
//         int b = SC.nextInt ();
//         int c = SC.nextInt();
//         if ( a > b){
//             if(a>c){
//             System.out.println("a is greater ");
//             }
             
//              else if(a<c){
//                 System.out.println("C is greater ");
//              }
//              else {
//                 System.out.println("a==b");
//              }
//             }
      
//         else if (a<b){
//             if(b<c){
//             System.out.println("c is greateer ");
//             }
//             else if(c>b){
//                 System.out.println("b is greater ");
//             }
//             else{
//                 System.out.println("b==c");
//              }
//             }
//             else{
//                 if(c<a){
//                     System.out.println("C is greater ");
//                 }
//                 else{
//                     System.out.println("a==c");
//                 }
//                 }
//             }
//         }        





        
//     }
// }




// import java.util.*;
// public class questionpractice{
//     public static void main ( String args []){
//         Scanner SC = new Scanner (System.in);
//         int days = SC.nextInt();
//   if ( days>0 & days < 7)
//   {
//         switch(days){
//         case 1:
//         System.out.println("monday");
//         break;
//         case 2:
//         System.out.println("Tday");
//         break;
//         case 3:
//         System.out.println("Wday");
//         break;
//         case 4:
//         System.out.println("Thrday");
//         break;
//         case 5:
//         System.out.println("friday");
//         break;
//         case 6:
//         System.out.println("satday");
//         break;
//         case 7:
//         System.out.println("sunday");
//         break;
//         }
//     }

//         else {

       
//         System.err.println("INVALD DAY");
//     }
// }

        
//     }







import java.util.Scanner;
public class questionpractice{
    public static void main ( String args []){
        Scanner SC = new Scanner (System.in);
        int a = SC.nextInt ();
        int b = SC.nextInt();
        int cal = SC.nextInt ();
       

         if ( cal >0 & cal <5 ){
        switch(cal){
            case 1 :
            System.out.println( a + b );
            break;

            case 2 :
            System.out.println( a - b );
            break;
            case 3 :
            System.out.println( a * b );
            break;
            case 4 :
            System.out.println( a / b );
            break;
        }
    }
    else {
        System.out.println("inalid input ");
    }



        
    }
}


