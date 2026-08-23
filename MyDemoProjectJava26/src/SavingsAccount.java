public class SavingsAccount extends Account{
    @Override
    void deposit() {
        System.out.println("I am depositing amount");
    }

    void sum(int a ,int b)
    {
        System.out.println("sum is "+(a+b));
    }
    void sum(String a ,String b)
    {
        System.out.println("sum is "+(a+b));
    }
}
