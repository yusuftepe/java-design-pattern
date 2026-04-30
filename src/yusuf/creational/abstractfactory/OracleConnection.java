package yusuf.creational.abstractfactory;

public class OracleConnection implements Connection {
    @Override
    public void connect() {
        System.out.println("[Oracle] Veritabanına güvenli bir şekilde bağlanıldı.");
    }
}