
public class Area{

int a ;
int b ;
     public double triangle ( int a , double b) {
          return  a * b ;
        }

    public double  rec (int a , double b){
    return (a * b)/2 ; 
}
    public static void main ( String args []){

Area myArea = new Area();
System.out.println(myArea.triangle(2, 4));
System.out.println(myArea.rec(7, 8));
    }
}