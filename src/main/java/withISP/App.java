package withISP;

public class App {
    public static void main(String[] args) {
        Chat chat=new WhatsApp();
        chat.chatFriend();
        Post post=new Instagram();
        post.publishPost();
        VideoCall videoCall=new WhatsApp();
        videoCall.makeVideoCall();
    }
}