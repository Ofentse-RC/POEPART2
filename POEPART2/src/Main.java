import java.util.Scanner;

void main() {
Login login = new Login();
Scanner scanner = new Scanner(System.in);

String registrationStatus = login.registerUser();
System.out.println(registrationStatus);

System.out.print("Enter username to login: ");
String userName = scanner.nextLine();

System.out.print("Enter password to login: ");
String password = scanner.nextLine();

boolean loginSuccess = login.loginUser(userName, password);
System.out.println(login.returnLoginStatus(loginSuccess));

    if (loginSuccess) {

        System.out.println("Welcome to QuickChat.");

        System.out.print("How many messages would you like to send?: ");
        int numMessages = Integer.parseInt(scanner.nextLine());

        int sentMessages = 0;

        while (true) {

            System.out.println("\nChoose an option:");
            System.out.println("1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");

            int option = Integer.parseInt(scanner.nextLine());

            if (option == 1) {

                for (int i = 0; i < numMessages; i++) {

                    System.out.print("Enter recipient number: ");
                    String recipient = scanner.nextLine();

                    System.out.print("Enter message: ");
                    String text = scanner.nextLine();

                    if (text.length() > 250) {

                        System.out.println("Please enter a message of less than 250 characters.");

                    } else {

                        System.out.println("Message sent");

                        Message msg = new Message(recipient, text);

                        System.out.println(msg.checkRecipientCell());

                        System.out.println(msg.printMessages());

                        System.out.println("\nChoose:");
                        System.out.println("1. Send Message");
                        System.out.println("2. Disregard Message");
                        System.out.println("3. Store Message");

                        int sendChoice = Integer.parseInt(scanner.nextLine());

                        System.out.println(msg.SentMessage(sendChoice));

                        if (sendChoice == 1) {
                            sentMessages++;
                        }
                    }
                }

                System.out.println("Total messages sent: " + sentMessages);
            }

            else if (option == 2) {
                System.out.println("Coming Soon.");
            }

            else if (option == 3) {
                System.out.println("Goodbye!");
                break;
            }

            else {
                System.out.println("Invalid option.");
            }
        }
    }
}
