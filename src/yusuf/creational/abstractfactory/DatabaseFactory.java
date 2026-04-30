package yusuf.creational.abstractfactory;

public interface DatabaseFactory {
    Connection createConnection();
    Command createCommand();
}
