package inventar;

public class Produs {
    public String idProdus;
    public String titlu;
    public double pret;
    public int stoc;
    public String brand;
    public float rating;
    public boolean esteGenius;
    public String idVanzator;

    public void actualizeazaPret(double pretNou) { this.pret = pretNou; }

    public boolean verificaSiBlocheazaStoc(int cantitate) { return true; }
}
