package withoutISP;

public class Test {
    public static void main(String[] args) {

        Instagram instagram=new Instagram();
        instagram.chatWithFriend();
        instagram.publishPost();

        WhatsApp whatsApp=new WhatsApp();
        whatsApp.chatWithFriend();
        whatsApp.makeVideoCall();
    }
}
