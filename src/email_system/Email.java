package email_system;

public class Email {
    private String sender;
    private String receiver;
    private String subject;
    private String content;

    public Email(String sender, String receiver, String subject, String content) {
        this.sender = sender;
        this.receiver = receiver;
        this.subject = subject;
        this.content = content;
    }

    public String getReceiver() {
        return receiver;
    }

    public String toString() {
        return "From: " + sender + "\nTo: " + receiver +
                "\nSubject: " + subject + "\nMessage: " + content;
    }
}