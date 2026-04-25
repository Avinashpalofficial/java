// 
 interface PaymentGateway {
    
    boolean processPayment(double amount);  // No body! Sirf declaration
    void generateReceipt(String orderId);
    boolean refund(String transactionId);
}
//  UPI Payment — Interface IMPLEMENT karta hai
class UPIPayment implements PaymentGateway {
    
    private String upiId;
    
    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }
    
    @Override
    public boolean processPayment(double amount) {
        System.out.println("UPI se payment ho rahi hai: ₹" + amount);
        System.out.println("UPI ID: " + upiId);
        // UPI specific logic...
        return true;
    }
    
    @Override
    public void generateReceipt(String orderId) {
        System.out.println("UPI Receipt Generated for Order: " + orderId);
    }
    
    @Override
    public boolean refund(String transactionId) {
        System.out.println("UPI Refund initiated: " + transactionId);
        return true;
    }
}

// Credit Card Payment — Same interface, alag implementation
 class CreditCardPayment implements PaymentGateway {
    
    private String cardNumber;
    private String cvv;
    
    public CreditCardPayment(String cardNumber, String cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }
    
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Credit Card se payment: ₹" + amount);
        System.out.println("Card: XXXX-XXXX-XXXX-" + cardNumber.substring(12));
        // Card validation, bank API call...
        return true;
    }
    
    @Override
    public void generateReceipt(String orderId) {
        System.out.println("Card Receipt Generated for Order: " + orderId);
    }
    
    @Override
    public boolean refund(String transactionId) {
        System.out.println("Card Refund: 5-7 business days lagenge!");
        return true;
    }
}
//  MAGIC — Yahan interface ka asli fayda dikhta hai!
class CheckoutService {
    
    // 🔑 KEY POINT: PaymentGateway type use kar raha hai, specific class nahi!
    public void checkout(PaymentGateway payment, double amount, String orderId) {
        
        System.out.println("=== Checkout Process ===");
        
        boolean success = payment.processPayment(amount);
        
        if (success) {
            payment.generateReceipt(orderId);
            System.out.println("Order Placed Successfully!");
        } else {
            System.out.println(" Payment Failed! Try again.");
        }
    }
}

// MAIN METHOD — Sab ek saath
public class ECommerceApp {
    public static void main(String[] args) {
        
        CheckoutService checkout = new CheckoutService();
        
        // UPI se pay karo
        PaymentGateway upi = new UPIPayment("rahul@okaxis");
        checkout.checkout(upi, 1499.0, "ORD-001");
        
        System.out.println("---");
        
        // Card se pay karo — SAME checkout method!
        PaymentGateway card = new CreditCardPayment("1234567890123456", "123");
        checkout.checkout(card, 2999.0, "ORD-002");
    }
}