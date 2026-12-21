public class WalletTest {
    public static void main(String[] args){
        MoMoWallet wallet1 = new MoMoWallet("Kwame Anto", "0243456753","1010");
        MoMoWallet wallet2 = new MoMoWallet("Yusif Amhad", "0503456336", "2302");

        //Testing valid and invalid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(2000));
        System.out.println("Invalid deposit: " + wallet2.deposit(0));

        //Testing withdrawal with a wrong pin
        System.out.println("Wrong pin withdrawal: " + wallet1.withdraw(200,"2111"));
        System.out.println("Successful withdrawal: " + wallet1.withdraw(200,"1010"));

        //Testing a transfer between the wallets
        System.out.println("Transfer between wallets: " + wallet1.transfer(wallet2, 400,"1010"));

        //Testing withdrawal larger than balance
        System.out.println("Withdrawal larger than balance: " + wallet1.withdraw(3000,"1010"));

        //Testing a withdrawal that breaks the daily limit
        wallet1.deposit(5000);
        System.out.println("Withdrawal that breaks the daily limit: " + wallet1.withdraw(5000,"1010"));

        //Testing a pin change
        System.out.println("Changing pin for wallet 2: " + wallet2.changePin("2302","2020"));

        //Testing invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet("Kofi Mensah", "1234567891","1236");
        }catch (IllegalArgumentException e){
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        //Printing both wallets
        System.out.println("\n----Wallet 1----");
        System.out.println(wallet1);

        System.out.println("\n----Wallet 2----");
        System.out.println(wallet2);



    }
}
