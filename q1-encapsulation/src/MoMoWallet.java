//Ofori Linux Obrimpong - 22460615
// q1-encapsulation
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        balance=0;
        if (!phoneNumber.matches("0[0-9]{9}")){
            throw new IllegalArgumentException("Phone number must be ten digits starting with a zero");
        }
        if (!pin.matches("[0-9]{4}")){
            throw new IllegalArgumentException("The pin must be exactly 4 digits");
        }

        this.ownerName=ownerName;
        this.phoneNumber=phoneNumber;
        this.pin=pin;
    }

    boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }

        balance += amount;
        transactionCount++;
        return true;
    }

    boolean withdraw(double amount, String pin){
        if (!this.pin.equals(pin)){
            return false;
        }
        if (amount <= 0){
            return false;
        }
        if (amount > balance){
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null){
            return false;
        }
        if (this == to){
            return false;
        }
        if (!this.withdraw(amount, pin)){
            return false;
        }
        if (!to.deposit(amount)){
            this.balance+= amount;
            this.withdrawnToday-= amount;
            this.transactionCount--;
            return false;
        }
        return true;
    }

    boolean changePin (String oldPin, String newPin){
        if(!this.pin.equals(oldPin)){
            return false;
        }
        if (!newPin.matches("[0-9]{4}")){
            return false;
        }

        this.pin=newPin;
        return true;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getOwnerName(){
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(7);
    }
    @Override
    public String toString(){
        return ownerName + "(" + getMaskedPhone() + "): GHS " + balance;
    }
}
