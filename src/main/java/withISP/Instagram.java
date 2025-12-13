package withISP;

public class Instagram implements Chat,Post {

    @Override
    public void chatFriend() {
        System.out.println("Chat with friend");
    }

    @Override
    public void publishPost() {
        System.out.println("Make post");
    }

}
