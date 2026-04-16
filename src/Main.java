import java.util.*;
        import email_system.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Email_Service service = new Email_Service();

        while (true) {
            System.out.println("\n1. Register User");
            System.out.println("2. Send Email");
            System.out.println("3. View Inbox");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter email id: ");
                    sc.nextLine();
                    String email = sc.nextLine();
                    service.registerUser(email);
                    break;

                case 2:
                    System.out.print("Sender: ");
                    sc.nextLine();
                    String sender = sc.nextLine();

                    System.out.print("Receiver: ");
                    String receiver = sc.nextLine();

                    System.out.print("Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Message: ");
                    String content = sc.nextLine();

                    service.sendEmail(sender, receiver, subject, content);
                    break;

                case 3:
                    System.out.print("Enter your email: ");
                    sc.nextLine();
                    String userEmail = sc.nextLine();

                    User user = service.findUser(userEmail);
                    if (user != null)
                        user.getInbox().showEmails();
                    else
                        System.out.println("User not found!");
                    break;

                case 4:
                    return;
            }
        }
    }
}