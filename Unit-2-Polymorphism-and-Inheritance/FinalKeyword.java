final class SecurityRules {
    void display() {
        System.out.println("This final class cannot be extended.");
    }
}

class Account {
    final int accountNumber = 1001;

    final void showAccount() {
        System.out.println("Account number: " + accountNumber);
    }
}

public class FinalKeyword {
    public static void main(String[] args) {
        new SecurityRules().display();
        new Account().showAccount();
    }
}