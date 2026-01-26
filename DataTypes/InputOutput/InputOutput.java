package InputOutput;
public class InputOutput {
    public static void main(String[] args) {
        // Output to the console
        System.out.println("Enter your name:");

        // Input from the console
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String name = scanner.nextLine();

        // Output the input back to the console
        System.out.println("Hello, " + name + "!");
        
        scanner.close();
    }
}
