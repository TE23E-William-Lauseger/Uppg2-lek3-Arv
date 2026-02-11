public class Lastbil extends Fordon {
    private int lastkapacitet;

    public Lastbil(String reg_nr, String ägare, String färg, int vikt, int lastkapacitet) {
        super(reg_nr, ägare, färg, vikt);
        this.lastkapacitet = lastkapacitet;
    }
    public int getLastkapacitet() {
        return lastkapacitet;
    }
}
