package klassen;

public class Trainer {

    private String name;
    private Mannschaft mannschaft;

    public Trainer(String name, Mannschaft mannschaft) {
        this.name = name;
        this.mannschaft = mannschaft;
    }

    public String getName() {
        return name;
    }

    public Mannschaft getMannschaft() {
        return mannschaft;
    }
}
