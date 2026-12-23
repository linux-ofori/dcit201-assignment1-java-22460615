public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient=recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send(){
        String shortMessage;
        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        } else {
            shortMessage = message;
        }

        if (!isValidRecipient()){
            return "Recipient is invalid";
        }
            return "Channel: " + getChannel() + "\nRecipient: " + recipient + "\nMessage: " + shortMessage + "\nCost: " + getCost();


    }

}
