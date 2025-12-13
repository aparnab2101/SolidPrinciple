package withDIP;

public class MySqlDb implements Database{

    public void connect(){
        System.out.println("Connected to MySql database");
    }
}
