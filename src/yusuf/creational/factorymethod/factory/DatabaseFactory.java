package yusuf.creational.factorymethod.factory;

import yusuf.creational.factorymethod.database.Database;
public abstract class DatabaseFactory {
    public abstract Database creatDatabase();

    public void startDatabaseService() {
        Database db = creatDatabase();
        db.connect();
    }
}
