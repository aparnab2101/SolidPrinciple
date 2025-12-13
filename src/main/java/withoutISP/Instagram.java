package withoutISP;

public class Instagram implements SocialMedia{
    @Override
    public void chatWithFriend() {
        System.out.println("Chat with friend");
    }

    @Override
    public void publishPost() {
        System.out.println("Make a post");
    }

    @Override
    public void makeVideoCall() {
        System.out.println("Make video call");
    }
}
