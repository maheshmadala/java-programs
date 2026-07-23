
  import  java.util.Scanner ;

public class DoWhileLoop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = 5;
        int num1, num2;

        do{
            System.out.println("1. Addition");
            System.out.println("2. Substraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice){

                case 1:
                    System.out.print("Enter num1: ");
                    num1 = sc.nextInt();
                    System.out.print("Enter num2: ");
                    num2 = sc.nextInt();
                    System.out.println("Addition Result: " + (num1 + num2));
                    break;

                case 2:
                    System.out.print("Enter num1: ");
                    num1 = sc.nextInt();
                    System.out.print("Enter num2: ");
                    num2 = sc.nextInt();
                    System.out.println("Substraction Result: " + (num1 - num2));
                    break;

                case 3:
                    System.out.print("Enter num1: ");
                    num1 = sc.nextInt();
                    System.out.print("Enter num2: ");
                    num2 = sc.nextInt();
                    System.out.println("Multiplication Result: " + (num1 * num2));
                    break;

                case 4:
                    System.out.print("Enter num1: ");
                    num1 = sc.nextInt();
                    System.out.print("Enter num2: ");
                    num2 = sc.nextInt();
                    System.out.println("Division Result: " + (num1 / num2));
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        }while(choice != 5);

        System.out.println("Program Halted");
    }
}