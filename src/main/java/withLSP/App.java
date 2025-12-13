package withLSP;

public class App {
    public static void main(String[] args) {
        SocialMedia socialMedia= new Instagram();
        socialMedia.chatWithFriend();

        SocialMedia socialMedia1=new WhatsApp();
        socialMedia1.chatWithFriend();
    }
}
