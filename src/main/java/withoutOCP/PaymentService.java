package withoutOCP;

public class PaymentService {
    public void pay(String type){
        if(type.equals("card")){
            System.out.println("Paid using card");
        } else if(type.equals("upi")){
            System.out.println("Paid using UPI");
        }
    }

}
