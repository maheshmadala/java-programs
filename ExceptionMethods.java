
  
                      import java.io.IOException;
               import java.util.Scanner;

          class ExceptionMethods{
   
   public static void CheckAge ( int age ) throws IOException {
  
           if (age <18){
        throw new IOException("Not valid age for Voting");
    }
            System.out.println("Valid for to vote ");
          }
         public static void main (String [] args ) {
      Scanner sc = new Scanner (System.in);
         int choice = 1;
       while (choice ==1) {
                                       
                      System.out.println( "Enter age");
                     int age = sc.nextInt();
                  try{
                         CheckAge(age);
                        }
           catch(IOException ex) {
                    System.out.println ("Not valid age for Voting");
   }
             finally {
                            System.out.println( "Ap Voter Association Checking System") ;
                                 }
                                 System.out.println ("Type 1 to continue or 0 to exit the program");
                          choice = sc.nextInt();
                       }
                             System.out.println(" program halted");
    }
      }