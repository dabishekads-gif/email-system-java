package email_system;

import java.util.*;

public class Email_Service {
    private List<User> users;

    public Email_Service() {
        users = new ArrayList<>();
    }

    public void registerUser(String emailId) {
        users.add(new User(emailId));
        System.out.println("User registered!");
    }

    public User findUser(String emailId) {
        for (User u : users) {
            if (u.getEmailId().equals(emailId))
                return u;
        }
        return null;
    }

    public void sendEmail(String sender, String receiver, String subject, String content) {
        User rec = findUser(receiver);

        if (rec != null) {
            Email email = new Email(sender, receiver, subject, content);
            rec.getInbox().receiveEmail(email);
            System.out.println("Email sent!");
        } else {
            System.out.println("Receiver not found!");
        }
    }
}