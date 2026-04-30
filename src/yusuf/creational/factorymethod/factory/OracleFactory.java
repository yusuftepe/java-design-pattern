package yusuf.creational.factorymethod.factory;

import yusuf.creational.factorymethod.database.Database;
import yusuf.creational.factorymethod.database.OracleDatabase;

public class OracleFactory extends DatabaseFactory{
    @Override
    public Database creatDatabase() {
        return new OracleDatabase();
    }
}
