package calcio;

public class Calciatore extends Giocatore {

    private String ruolo;

    public Calciatore(String nome, String ruolo, int numero, String squadra) {
        super(nome, numero, squadra);
        this.ruolo = ruolo;
    }

    @Override
    public String toString() {
        return super.toString() + "ruolo=" + ruolo;
    }

}
