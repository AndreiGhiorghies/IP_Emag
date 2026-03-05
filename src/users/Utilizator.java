package users;

public abstract class Utilizator {
    public String id;
    public String email;
    protected String parola;

    public boolean autentificare() {return true;}
}