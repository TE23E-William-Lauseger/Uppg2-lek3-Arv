public class Fordon {
    private String reg_nr;
    private String ägare;
    private String färg;
    private int vikt;

    public Fordon(String reg_nr, String ägare, String färg, int vikt){
        this.reg_nr = reg_nr;
        this.ägare = ägare;
        this.färg = färg;
        this.vikt = vikt;   
    }
    public String getReg_nr() {
        return reg_nr;
    }
    public void FordonsetReg_nr(String reg_nr) {
        if (reg_nr.matches("[A-Za-z]{3}+[0-9]{3}+")) {
            this.reg_nr = reg_nr;
        }
        else {
            throw new IllegalArgumentException("Registreringsnumret är fel");
        }
    }
    public String getÄgare() {
        return ägare;
    }
    public String getFärg() {
        return färg;
    }
    public int getVikt() {
        return vikt;
    }
    
}
