package bowling;

/**
 * Le dixième tour : 2 lancers, plus 1 lancer supplémentaire en cas de spare
 * et 2 en cas de strike (3 lancers au maximum). Il n'a pas de bonus :
 * ses lancers supplémentaires sont directement comptés dans son score.
 */
public class DernierTour extends Tour {

    @Override
    public boolean estTermine() {
        if (nombreDeLancers() < 2) {
            return false;
        }
        if (nombreDeLancers() == 2) {
            // pas de lancer en plus s'il n'y a ni strike ni spare
            return lancers.get(0) + lancers.get(1) < NOMBRE_DE_QUILLES;
        }
        return true;
    }

    @Override
    protected int quillesDebout() {
        int restantes = NOMBRE_DE_QUILLES;
        for (int quilles : lancers) {
            restantes -= quilles;
            if (restantes == 0) {
                restantes = NOMBRE_DE_QUILLES; // les quilles sont remises en place
            }
        }
        return restantes;
    }

    @Override
    public int score() {
        return quillesAbattues();
    }
}