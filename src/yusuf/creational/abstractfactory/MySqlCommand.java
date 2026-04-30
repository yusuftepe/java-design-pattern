package yusuf.creational.abstractfactory;

public class MySqlCommand implements Command{
    @Override
    public void executeQuery(String query) {
        System.out.println("The [MySQL] query is being executed.");
    }
}
