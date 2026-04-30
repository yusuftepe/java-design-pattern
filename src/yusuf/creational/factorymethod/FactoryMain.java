package yusuf.creational.factorymethod;

import yusuf.creational.factorymethod.factory.DatabaseFactory;
import yusuf.creational.factorymethod.factory.MySQLFactory;
import yusuf.creational.factorymethod.factory.OracleFactory;

public class FactoryMain {
    public static void main(String[] args) {
        DatabaseFactory factory;

        String dbType = "MySQL";
        if (dbType.equalsIgnoreCase("MySQL")) {
            factory = new MySQLFactory();
        } else {
            factory = new OracleFactory();
        }

        factory.startDatabaseService();
    }
}
