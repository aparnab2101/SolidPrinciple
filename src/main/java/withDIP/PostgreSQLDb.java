package withDIP;

public class PostgreSQLDb implements Database{
    @Override
    public void connect() {
        System.out.println("Connected to PostgreSQL database");
    }
}
