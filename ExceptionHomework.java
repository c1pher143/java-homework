import java.util.Scanner;
import java.io.File;

public class ExceptionHomework {
    private static class FirstException extends Exception {
        public FirstException(String msg) {
            super(msg);
        }
    }

    private static class SecondException extends Exception {
        public SecondException(String msg) {
            super(msg);
        }
    }

    private static class ThirdException extends Exception {
        public ThirdException(String msg) {
            super(msg);
        }
    }

    //1.
    public static void task1(Scanner scanner) {
        try {
            System.out.println("Enter integer num: ");
            int num = scanner.nextInt();
            if (num == 0) {
                throw new ArithmeticException("Can't divide by zero");
            }
            System.out.println("Reciprocal number: " + (1.0 / num));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: The number is not an integer");
            scanner.nextLine();
        }
    }

    //2
    public static void task2(Scanner scanner) {
        try {
            System.out.println("Enter array size: ");
            int size = scanner.nextInt();
            int[] array = new int[size];
            int sum = 0;

            System.out.println("Enter array elements: ");
            for (int i = 0; i < size; i++) {
                if (!scanner.hasNextInt()) {
                    throw new IllegalArgumentException("Input is not an integer");
                }
                array[i] = scanner.nextInt();
                sum += array[i];
            }
            System.out.println("Sum: " + sum);
        } catch (Exception e) {
            System.out.println("Error: " + (e.getMessage() != null ? e.getMessage() : "incorrect."));
            scanner.nextLine();
        }
    }

    //3
    public static void task3(Scanner scanner) {
        try {
            System.out.println("Enter the first number: ");
            double a = scanner.nextDouble();
            System.out.println("Enter the second number: ");
            double b = scanner.nextDouble();

            if (b == 0) {
                throw new ArithmeticException("The second number can't be 0.");
            }
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: incorrect input");
            scanner.nextLine();
        }
    }

    //4
    public static void task4(Scanner scanner) {
        scanner.nextLine();
        System.out.println("Enter file name: ");
        String fileName = scanner.nextLine();

        try {
            File file = new File(fileName);
            if (!file.exists() || !file.canRead()) {
                throw new RuntimeException("File doesn't exist or impossible to open.");
            }
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
            fileScanner.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //5
    public static void task5(Scanner scanner) {
        try {
            System.out.println("ENter integer number: ");
            int num = scanner.nextInt();
            if (num < 0) {
                throw new IllegalArgumentException();
            }
            System.out.println("Square root: " + Math.sqrt(num));
        } catch (Exception e) {
            System.out.println("Invalid number");
            scanner.nextLine();
        } finally {
            System.out.println("Good bye");
        }
    }

    //6
    private static void throwThreeExceptions(int choice) throws FirstException, SecondException, ThirdException {
        if (choice == 1) {
            throw new FirstException("The first exception was triggered");
        }
        if (choice == 2) {
            throw new SecondException("The second exception was triggered");
        }
        throw new ThirdException("The third exception was triggered");
    }

    public static void task6() {
        try {
            throwThreeExceptions(2);
        } catch (FirstException | SecondException | ThirdException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    //7
    public static void task7(Scanner scanner) {
        try {
            System.out.println("Enter your age: ");
            int age = scanner.nextInt();
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Your age must be between 0 and 120.");
            }
            System.out.println("Your age: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: enter integer number.");
            scanner.nextLine();
        }
    }

    //8
    public static void task8(Scanner scanner) {
        scanner.nextLine();
        try {
            System.out.println("Enter email: ");
            String email = scanner.nextLine();
            String[] parts = email.split("@", -1);
            if (parts.length != 2 || parts[0].isEmpty() || !parts[1].contains(".") || email.contains(" ")) {
                throw new IllegalArgumentException("Incorrect email format.");
            }
            System.out.println("Email is correct.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //9
    public static void task9(Scanner scanner) {
        try {
            System.out.println("Enter the first num: ");
            int a = scanner.nextInt();
            System.out.println("Enter the second num: ");
            int b = scanner.nextInt();
            if (b <= 0) {
                throw new IllegalArgumentException("The second number must be bigger than 0.");
            }
            System.out.println(a / b);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: enter integer numbers.");
            scanner.nextLine();
        }
    }

    //10
    public static void task10(Scanner scanner) {
        scanner.nextLine();
        System.out.println("Enter file name: ");
        String fileName = scanner.nextLine();

        try {
            File file = new File(fileName);
            if (!file.exists() || !file.canRead()) {
                throw new RuntimeException("The file does not exist or it is unable read.");
            }
            Scanner fileScanner = new Scanner(file);
            int wordCount = 0;
            while (fileScanner.hasNext()) {
                fileScanner.next();
                wordCount++;
            }
            fileScanner.close();
            System.out.println("Amount of words: " + wordCount);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //11
    /*public static void task11(Scanner scanner) {
        scanner.nextLine();
        try {
            System.out.println("Enter the line: ");
            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()) {
                throw new IllegalArgumentException("The line can't be empty or null.");
            }
            //chi stacvel
        }
    }*/
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        task1(scanner);
        task2(scanner);
        task3(scanner);
        task4(scanner);
        task5(scanner);
        task6();
        task7(scanner);
        task8(scanner);
        task9(scanner);
        task10(scanner);
        //task11(scanner);
        scanner.close();
    }
}
