   import java.util.Scanner ;
    class WhileLoop {
    public static void main (String [] args ) { 
        Scanner  sc = new Scanner (System.in) ;
           
            int num = 1 ;
             int sum = 0 ;
                 
while(num != 0 ) {
     System .out .println( "Enter  number  (0 to stop) :  ");
        num = sc.nextInt();
   sum = sum + num ;
          } 
   System.out.println(" sum =" + sum);
System.out.println (" program Halted");
} 
   }
      
    