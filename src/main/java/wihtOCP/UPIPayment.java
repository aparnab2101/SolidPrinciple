package wihtOCP;

public class UPIPayment implements Payment{

    @Override
    public void payment() {
        System.out.println("Paid using UPI");
    }
}
