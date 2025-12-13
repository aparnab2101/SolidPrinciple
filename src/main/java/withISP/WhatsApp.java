package withISP;

public class WhatsApp implements VideoCall,Chat{
    @Override
    public void chatFriend() {
        System.out.println("Chat with friend");
    }

    @Override
    public void makeVideoCall() {
        System.out.println("Make videocall");
    }
}
