package wihtOCP;

public class CardPayment implements Payment{

    @Override
    public void payment() {
        System.out.println("Paid using card");
    }
}
