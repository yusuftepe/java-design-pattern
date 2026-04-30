package yusuf.creational.abstractfactory;

public class MySqlConnection implements Connection{
    @Override
    public void connect() {
        System.out.println("Connected to the [MySql] database safety.");
    }
}
