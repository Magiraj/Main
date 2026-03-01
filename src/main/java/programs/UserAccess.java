package programs;

public class UserAccess {

    public static void main(String[] args) {
        Bank_Class m=new Bank_Class(10000);
        System.out.println(m.getAccount_balance());
        m.deposit(5000);
        System.out.println(m.getAccount_balance());
        m.withdraw(200000);
        System.out.println(m.getAccount_balance());
    }
}
