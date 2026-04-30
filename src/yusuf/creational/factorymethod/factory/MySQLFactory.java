package yusuf.creational.factorymethod.factory;

import yusuf.creational.factorymethod.database.Database;
import yusuf.creational.factorymethod.database.MySQLDatabase;

public class MySQLFactory extends DatabaseFactory{
    @Override
    public Database creatDatabase() {
        return new MySQLDatabase();
    }
}
