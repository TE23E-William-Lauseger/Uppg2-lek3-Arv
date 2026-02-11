public class Bil extends Fordon {
    private int sittplatser;

    public Bil(String reg_nr, String ägare, String färg, int vikt, int sittplatser) {
        super(reg_nr, ägare, färg, vikt);
        this.sittplatser = sittplatser;
    }
    public int getSittplatser() {
        return sittplatser;
    }
}
