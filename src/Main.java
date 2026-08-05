
public class Main {

    public static void main(String[] args) {
        int first_number = 12;
        int second_number = 5;
        System.out.println("Initial first number = " + first_number);
        System.out.println("Initial second number = " + second_number);
        int[] menu = {1, 6, 8, 9, 10};
        String selected_operation;

        int i = 0;
        while (i < menu.length) {
            int choice = menu[i];

            switch (choice) {
                case 1:
                    selected_operation = "Addition";
                    System.out.println("Selected operation : " + selected_operation);
                    int add = first_number + second_number;
                    System.out.println("Result =" + add);
                    break;
                case 2:
                    selected_operation = "Subtraction";
                    System.out.println("Selected operation : " + selected_operation);
                    int sub = first_number - second_number;
                    System.out.println("Result = " + sub);
                    break;
                case 3:
                    selected_operation = "Multiplication";
                    System.out.println("Selected operation : " + selected_operation);
                    int mul = first_number * second_number;
                    System.out.println("Result = " + mul);
                    break;
                case 4:
                    selected_operation = "Division";
                    System.out.println("Selected operation : " + selected_operation);
                    if (second_number != 0) {
                        int div = first_number / second_number;
                        System.out.println("Result = " + div);
                    } else {
                        System.out.println("Error : Second number cannot be zero.");
                    }
                    break;
                case 5:
                    selected_operation = "Remainder";
                    System.out.println("Selected operation : " + selected_operation);
                    if (second_number != 0) {
                        int Remainder = first_number % second_number;
                        System.out.println("Result = " + Remainder);
                    } else {
                        System.out.println("Error : Second number cannot be zero.");
                    }
                    break;
                case 6:
                    selected_operation = "Increment first number";
                    System.out.println("Selected operation : " + selected_operation);
                    first_number++;
                    System.out.println("Updated First Number= " + first_number);
                    break;
                case 7:
                    selected_operation = "Decrement second number";
                    System.out.println("Selected operation : " + selected_operation);
                    second_number--;
                    System.out.println("Updated Second Number= " + second_number);
                    break;
                case 8:
                    selected_operation = "Comparison";
                    System.out.println("Selected operation : " + selected_operation);
                    String res = first_number > second_number ? "First number is greater than second number" : "Second number is greater than first number";
                    System.out.println(res);
                    break;
                case 9:
                    selected_operation = "Change Sign";
                    System.out.println("Selected operation : " + selected_operation);

                    first_number = -first_number;   // Unary minus
                    System.out.println("Updated First Number : " + first_number);
                    break;
                case 10:
                    selected_operation = "Exit";
                    System.out.println("Selected operation : " + selected_operation);
                    System.out.println("Operator Explorer Closed.");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }

            i++;
        }

    }
}
