package yusuf.creational.factorymethod.database;

public interface Database {
    void connect();
    void executeQuery(String sql);
}
