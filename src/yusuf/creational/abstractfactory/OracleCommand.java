package yusuf.creational.abstractfactory;

public class OracleCommand implements Command {
    @Override
    public void executeQuery(String query) {
        System.out.println("[Oracle] Sorgu çalıştırılıyor: " + query);
    }
}
