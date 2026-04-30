package yusuf.creational.abstractfactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== MySQL Ortamı Testi ===");
        DatabaseFactory mysqlFactory = new MySqlFactory();
        DatabaseApplication app1 = new DatabaseApplication(mysqlFactory);
        app1.run("SELECT * FROM users");

        System.out.println("\n=== Oracle Ortamı Testi ===");
        DatabaseFactory oracleFactory = new OracleFactory();
        DatabaseApplication app2 = new DatabaseApplication(oracleFactory);
        app2.run("SELECT * FROM employees");
    }
}