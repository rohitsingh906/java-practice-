// import java.util.*;
// public class Function {
//     public static  void  myFunction(String  name ){
//         System.out.println(name);

//     }
//     public static void main ( String args[] ){
//         Scanner SC= new Scanner (System.in);
//         String name = SC.nextLine();
//         myFunction(name);
        

//     }
    
// }



import java.util.*;
public class Function {
    
    public static  void  myFunction(int  n ){
        int fact =1;
        for (int  i=n;i>=1;i--){
      fact = fact*i;

        }
        System.out.println(fact );
        return;
    }

public static void main ( String args[]){
    Scanner SC=new Scanner (System.in);
    int n=SC.nextInt();


    myFunction(n);
    }   }
