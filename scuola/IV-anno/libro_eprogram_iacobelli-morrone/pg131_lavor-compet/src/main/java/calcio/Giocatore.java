package calcio;

public class Giocatore {

    private String nome;
    private String squadra;
    private int numero;

    public Giocatore(String nome, int numero, String squadra) {
        this.nome = nome;
        this.numero = numero;
        this.squadra = squadra;
    }

    public String getNome() {
        return nome;
    }

    public String getSquadra() {
        return squadra;
    }

    public String toString() {
        return "Nome: " + nome
                + " numero: " + numero
                + " squadra: " + squadra;
    }
}
