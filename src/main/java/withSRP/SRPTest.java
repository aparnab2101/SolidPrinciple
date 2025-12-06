package withSRP;

public class SRPTest {
    public static void main(String[] args) {

        ProductService productService=new ProductService();
        productService.addProduct();

        NotificationService notificationService=new NotificationService();
        notificationService.sendNotification();

        EmailService emailService=new EmailService();
        emailService.sendEmail();

    }
}
