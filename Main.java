import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChatSystem chat = new ChatSystem();
        boolean running = true;

        System.out.println("=== OOP Chat System Started ===");

        while (running) {
            System.out.println("\n1. Create User");
            System.out.println("2. Send Message");
            System.out.println("3. View Messages");
            System.out.println("4. Broadcast Message (Admin Only)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter user name: ");
                    String name = scanner.nextLine();
                    System.out.print("Is this user an Admin? (yes/no): ");
                    boolean isAdmin = scanner.nextLine().equalsIgnoreCase("yes");
                    chat.addUser(name, isAdmin);
                    break;

                case "2":
                    System.out.print("Enter sender name: ");
                    String sender = scanner.nextLine();
                    System.out.print("Enter receiver name: ");
                    String receiver = scanner.nextLine();
                    System.out.print("Enter message: ");
                    String msg = scanner.nextLine();
                    chat.sendMessage(sender, receiver, msg);
                    break;

                case "3":
                    System.out.print("Enter user name to view messages: ");
                    String viewUser = scanner.nextLine();
                    chat.viewMessages(viewUser);
                    break;

                case "4":
                    System.out.print("Enter Admin name: ");
                    String admin = scanner.nextLine();
                    System.out.print("Enter broadcast message: ");
                    String bMsg = scanner.nextLine();
                    chat.broadcastMessage(admin, bMsg);
                    break;

                case "5":
                    running = false;
                    System.out.println("Exiting the system...");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}
