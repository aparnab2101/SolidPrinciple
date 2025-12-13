package withDIP;

public class UserService{

    private Database database;

    public UserService(Database database){
        this.database=database;
    }

    public void saveUser(){
        database.connect();
        System.out.println("User saved");
    }
}
