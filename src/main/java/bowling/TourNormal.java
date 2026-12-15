package bowling;

/**
 * Un des 9 premiers tours : 1 lancer en cas de strike, 2 lancers sinon.
 */
public class TourNormal extends Tour {

    /** @return vrai si les 10 quilles sont tombées au premier lancer */
    public boolean estStrike() {
        return nombreDeLancers() >= 1 && lancers.get(0) == NOMBRE_DE_QUILLES;
    }

    /** @return vrai si les 10 quilles sont tombées en 2 lancers (hors strike) */
    public boolean estSpare() {
        return !estStrike() && nombreDeLancers() == 2 && quillesAbattues() == NOMBRE_DE_QUILLES;
    }

    @Override
    public boolean estTermine() {
        return estStrike() || nombreDeLancers() == 2;
    }

    @Override
    protected int quillesDebout() {
        return NOMBRE_DE_QUILLES - (nombreDeLancers() == 1 ? lancers.get(0) : 0);
    }

    @Override
    public int score() {
        if (estStrike()) {
            return NOMBRE_DE_QUILLES + bonus(2);
        }
        if (estSpare()) {
            return NOMBRE_DE_QUILLES + bonus(1);
        }
        return quillesAbattues();
    }
}
