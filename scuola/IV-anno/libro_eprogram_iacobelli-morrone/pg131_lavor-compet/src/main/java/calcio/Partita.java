package calcio;

public class Partita {

    public String squadraCasa;
    public String squadraOspite;
    public String arbitro;
    public Goal[] goal;

    public Partita(String squadraCasa, String squadraOspite, String arbitro, Goal[] goal) {
        this.squadraCasa = squadraCasa;
        this.squadraOspite = squadraOspite;
        this.arbitro = arbitro;
        this.goal = goal;
    }

    public String toString() {
        String ret;
        ret = squadraCasa + "-" + squadraOspite;
        ret = ret + ": " + risultato() + " (arbitro: " + arbitro + ")" + "\n";
        for (Goal goal1 : goal) {
            ret = ret + " " + goal1.getMarcatore().getNome();
            ret = ret + " " + goal1.getMinuto() + "'";
        }
        return ret;
    }

    public String vincitrice() {
        String ret = null;
        if (risCasa() > risTrasferta()) {
            ret = squadraCasa;
        } 
        else if (risCasa() < risTrasferta()) {
            ret = squadraOspite;
        } 
        else {
            ret = "pari";
        }
        return ret;
    }

    public String risultato() {
        String ret;
        ret = risCasa() + "-" + risTrasferta();
        return ret;
    }

    public int risCasa() {
        int ris = 0;
        for (Goal goal1 : goal) {
            if (goal1.getMarcatore().getSquadra().equals(squadraCasa) && (!goal1.autogoal())) {
                ris++;
            }
            if (goal1.getMarcatore().getSquadra().equals(squadraOspite) && (goal1.autogoal())) {
                ris++;
            }
        }
        return ris;
    }

    public int risTrasferta() {
        int ris = 0;
        for (Goal goal1 : goal) {
            if (goal1.getMarcatore().getSquadra().equals(squadraOspite) && (!goal1.autogoal())) {
                ris++;
            }
            if (goal1.getMarcatore().getSquadra().equals(squadraCasa) && (goal1.autogoal())) {
                ris++;
            }
        }
        return ris;
    }
}
