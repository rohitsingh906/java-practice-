// public class pattern {
//         public static void main (String [] args ){ 
//         int i =5;
//         int j = 4;
//         for (j =1 ; j <=4 ; j++){
//              for ( i=1; i<=5;i++){
//             System.out.print("*");
//          }
//          System.out.println();
//     }
    
// }
// }










// import java.util.*;
// public class Pattern {
//      public static void main (String [] args ){
//           int i=1;
//           int j =1;
//           for (j=1; j<=5 ; j++){
//                for ( i=1; i<=5;i++){
//                     System.out.print("*");

//                }
//                System.out.println();
//           }


//      }

// }







// import java.util.*;
public class Pattern {
     public static void main (String [] args ){
  
     // int x=4;
     // int y=4;
     
     for( int i=1; i<=4;i++){
          for (int j=1; j<=4;j++){
               if ( i ==1  || i == 4 ){
               System.out.print("*");
          }
               else if ( i==2 && j==1 || i ==2 && j== 4 ){
                  System.out.print("*"); 
               }
                else if ( i==3 && j==1 || i==3 && j==5 ){
                  System.out.print("*"); 
               }
               System.out.print(" ");
          }
          System.out.println();
     }
     }

     }

