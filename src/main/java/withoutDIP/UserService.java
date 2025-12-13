package withoutDIP;

public class UserService {
    private MyDatabase myDatabase;

    public void saveUser(){
        myDatabase.connect();
        System.out.println("User saved");
    }
}
