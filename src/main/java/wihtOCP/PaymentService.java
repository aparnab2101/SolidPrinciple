package wihtOCP;

public class PaymentService {
   Payment payment;

   public  PaymentService(Payment payment){
       this.payment=payment;
   }

   public void makePayment(){
       payment.payment();
   }

}
