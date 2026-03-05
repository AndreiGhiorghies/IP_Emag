package users;

import inventar.Produs;

import java.util.List;

public class Client extends Utilizator {
    public String nume;
    public String adresaLivrare;
    public List<Produs> favorite;

    public void adaugaInCos(Produs p) { }
    public void salveazaLaFavorite(Produs p) { }
}
