class Account {
     public int balance = 10000;

}
public class BankAccount {
    public static void main(String[] args) {

        Account account = new Account();

        account.balance = -50000;

        System.out.println(account.balance);

    }
}
