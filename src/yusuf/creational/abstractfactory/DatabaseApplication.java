package yusuf.creational.abstractfactory;

public class DatabaseApplication {
    private final Connection connection;
    private final Command command;

    public DatabaseApplication(DatabaseFactory factory) {
        this.connection = factory.createConnection();
        this.command = factory.createCommand();
    }

    public void run(String query) {
        connection.connect();
        command.executeQuery(query);
    }
}