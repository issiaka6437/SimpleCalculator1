import java.util.Scanner;

public class Main {
    public static void main (String[] args)


    {
//        Scanner scannerObject = new Scanner(System.in);
//
//        System.out.println("Arithmetic Calculator");
//        System.out.println("------------------------");
//
//
//        while (true){
//            System.out.println("Addition +");
//            System.out.println("Subtraction -");
//            System.out.println("Multiplication *");
//            System.out.println("Division /");
//            System.out.println("Exiting Calculator, Good Bye!");
//
//
//            System.out.println("Choose the Operatoration");
//            int choice = scannerObject.nextInt();
//
//            if (choice==5){
//                System.out.println("Exiting the Calculator");
//                break;
//            }
//
//            System.out.println("Enter the first number");
//            double num1 = scannerObject.nextDouble();
//
//            System.out.println("Enter the second number");
//            double num2 = scannerObject.nextDouble();
//
//            switch (choice){
//                case 1:
//                    System.out.println("Your Result: " + (num1 + num2));
//                    break;
//                case 2:
//                    System.out.println("Your Result: " + (num1-num2));
//                    break;
//                case 3:
//                    System.out.println("Your Result: " + (num1*num2));
//                    break;
//                case 4:
//                    System.out.println("Your Result: " + (num1/num2));
//                    break;
//
//            }if (num2!=0){
//                System.out.println(num1/num2);
//            }else{
//                System.out.println("Invalid Operation");
//
//                break;
//            }
//            scannerObject.close();
//
//
//
//
//
//        }
//





        Scanner scanner = new Scanner(System.in);

        System.out.println("Simple Arithmetic Calculator");
        System.out.println("...............................");

        while(true) {11
            System.out.println("Choose an operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice (1-5): ");
            int choice = scanner.nextInt();

            if (choice == 5) {
                System.out.println("Exiting Calculator. Good Bye");
                break;

            }
            System.out.println("Enter the first number: ");
            double num1 = scanner.nextDouble();

            System.out.println("Enter the second number: ");
            double num2 = scanner.nextDouble();

            switch (choice) {
                case 1:
                    System.out.println("Result: " + (num1 + num2));
                    break;
                case 2:
                    System.out.println("Result: " + (num1 - num2));
                    break;
                case 3:
                    System.out.println("Result: " + (num1 * num2));
                    break;
                case 4:
                    System.out.println("Result: " + (num1 / num2));
                    break;

            }
            if (num2 != 0) {
                System.out.println("Your final Result for: num1 num2");
            } else {
                System.out.println("Division by zero is not allowed");
            }
            break;

//            default:
//            System.out.println("Invalid choice. Please choose a valid operation");

        }scanner.close();

        }
    }

