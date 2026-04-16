package email_system;

import java.util.*;

public class Inbox {
    private List<Email> emails;

    public Inbox() {
        emails = new ArrayList<>();
    }

    public void receiveEmail(Email email) {
        emails.add(email);
    }

    public void showEmails() {
        if (emails.isEmpty()) {
            System.out.println("Inbox is empty.");
            return;
        }
        for (int i = 0; i < emails.size(); i++) {
            System.out.println("\nEmail " + i);
            System.out.println(emails.get(i));
        }
    }
}