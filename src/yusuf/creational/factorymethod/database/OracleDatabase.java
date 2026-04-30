package yusuf.creational.factorymethod.database;

public class OracleDatabase implements Database{
    @Override
    public void connect() {
        System.out.println("Connected to MySQL database.");
    }

    @Override
    public void executeQuery(String sql) {
        System.out.println("A query is being executed on Oracle." + sql);

    }
}
