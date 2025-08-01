




// for loop 

// public class Loops {
//     public static void main(String args[]){
//         for (int i=0;i<=11;i++){
//             System.out.println(i);
//         }
//     }
    
// }


//  while loop 

// public class Loops{

//     public static void main(String args []){
//         int i=0;
//         while (i<=10){
//             System.err.println(i);
//             i++;
//         }

//     }
//     }




// // do while loop

// public class Loops {
//     public static void main(String args[]){
//         int i=0;
//         do {
//             System.err.println(i);
//             i++;
//         }
//         while ( i<=10);
//     }
// }


// public class Lopps{
//     public static void main(String args[]){
//         int i=12;
//         while(i<11){
//             System.err.println("rohit");
//         }
//         do{
//             System.out.println("rohit");

//         }
//         while(i<11);              
//                 //above while will false so i will come to do loop and we know do always executed once before the condition check
//                 // so it executes once then i  will come to below while loop it check the condition hence it false so only one time "rohit " will print   

//     }
// }




// table 
import java .util.*;
public class Loops {
    public static void main(String args[]){
        int i=1;
        Scanner SC =new Scanner (System.in);
        System.out.println("enter the number for waht table you want :");
        int n = SC.nextInt();
        for(i=1;i<=10;i++){
            System.out.println(n*i);
        }

    }
    
}