package klassen;

public class Erfolg {

    private int pokale;

    public Erfolg(int pokale) {
        this.pokale = pokale;
    }

    public int getPokale() {
        return pokale;
    }

    public String getKategorie() {
        if (pokale <= 3) {
            return "Erfolgreich";
        } else {
            return "Sehr erfolgreich";
        }
    }
}
