public abstract class Account {

    int accountNo;
    void withdraw()
    {
        System.out.println("I am withdrawing amount");
    }
    abstract void deposit();
}
