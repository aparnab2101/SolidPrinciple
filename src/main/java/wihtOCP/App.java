package wihtOCP;

public class App {
    public static void main(String[] args) {
        Payment payment=new CardPayment();
        Payment payment1=new UPIPayment();
        PaymentService cardService=new PaymentService(payment);
        PaymentService upiService=new PaymentService(payment1);
        cardService.makePayment();
        upiService.makePayment();
    }
}
