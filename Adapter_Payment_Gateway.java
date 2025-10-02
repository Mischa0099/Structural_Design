import java.util.Scanner;

interface NewPaymentGateway {
    void pay(int amount);
}

class LegacyBankAPI {
    public void makePayment(int amountInPaise) {
        System.out.println("Paid ₹" + (amountInPaise/100) + " using LegacyBankAPI");
    }
}

class ModernWalletAPI {
    public void sendMoney(int amount) {
        System.out.println("Paid \u20b9" + amount + " using ModernWalletAPI");
    }
}

class PaymentAdapter implements NewPaymentGateway {
    private Object gateway;
    public PaymentAdapter(Object gateway) {
        this.gateway = gateway;
    }
    public void pay(int amount) {
        if (gateway instanceof LegacyBankAPI) {
            ((LegacyBankAPI)gateway).makePayment(amount * 100);
        } else if (gateway instanceof ModernWalletAPI) {
            ((ModernWalletAPI)gateway).sendMoney(amount);
        } else {
            throw new IllegalArgumentException("Unknown gateway type");
        }
    }
}

public class Adapter_Payment_Gateway {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose payment gateway (legacy/modern):");
        String type = sc.nextLine().trim();
        NewPaymentGateway payment;
        if (type.equalsIgnoreCase("legacy")) {
            payment = new PaymentAdapter(new LegacyBankAPI());
        } else if (type.equalsIgnoreCase("modern")) {
            payment = new PaymentAdapter(new ModernWalletAPI());
        } else {
            System.out.println("Unknown gateway type. Defaulting to legacy.");
            payment = new PaymentAdapter(new LegacyBankAPI());
        }
        System.out.println("Enter amount in rupees:");
        int amount = sc.nextInt();
        payment.pay(amount);
        sc.close();
    }
}