package commerce;

import java.util.ArrayList;
import java.util.List;

public class CosCumparaturi {
    public double valoareTotala;
    public List<ItemCos> iteme = new ArrayList<>();

    public void golesteCos() {
        this.iteme.clear();
        this.valoareTotala = 0.0;
    }
}
