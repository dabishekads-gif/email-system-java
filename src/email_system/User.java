package email_system;

public class User {
    private String emailId;
    private Inbox inbox;

    public User(String emailId) {
        this.emailId = emailId;
        this.inbox = new Inbox();
    }

    public String getEmailId() {
        return emailId;
    }

    public Inbox getInbox() {
        return inbox;
    }
}