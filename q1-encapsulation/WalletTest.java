// Name:Abofour Ferdinard Kumi | ID: 22483364 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0207654321", "5678");

        System.out.println("Valid deposit: " + ama.deposit(1000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(200, "1234"));
        System.out.println("Transfer: " + ama.transfer(kofi, 100, "1234"));
        System.out.println("More than balance: " + ama.withdraw(50000, "1234"));

        ama.deposit(10000);
        System.out.println("Over daily limit: " + ama.withdraw(4800, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}