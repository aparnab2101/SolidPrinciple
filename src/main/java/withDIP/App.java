package withDIP;

public class App {
    public static void main(String[] args) {

        MySqlDb mySqlDb=new MySqlDb();
        UserService userService=new UserService(mySqlDb);
        userService.saveUser();

        PostgreSQLDb postgreSQLDb=new PostgreSQLDb();
        UserService userService1=new UserService(postgreSQLDb);
        userService1.saveUser();
    }
}
