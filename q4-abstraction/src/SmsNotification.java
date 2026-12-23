public class SmsNotification extends Notification implements Schedulable{
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient(){
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost(){
        int characters = getMessage().length();
        int units = (int) Math.ceil(characters/160);
        return units * 0.05;
    }

    @Override
    public String schedule(String dateTime){
        return "SMS Notification is scheduled for " + dateTime;
    }
}
