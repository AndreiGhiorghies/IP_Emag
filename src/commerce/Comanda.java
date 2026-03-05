package commerce;
import java.util.Date;

public class Comanda {
    public String idComanda;
    public Date dataPlasare;
    public double total;
    public String status;

    public void finalizareCheckout() { }
    private void recalculareTransport() {  }
    private void executaLockingStoc() { }
}
