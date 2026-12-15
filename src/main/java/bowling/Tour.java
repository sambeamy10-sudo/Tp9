package bowling;

import java.util.ArrayList;
import java.util.List;

/**
 * Un tour d'une partie de bowling : il mémorise les lancers du joueur
 * et sait calculer les points qu'il rapporte.
 * Chaque tour connaît le tour suivant, ce qui permet de calculer les bonus
 * des spares et des strikes.
 */
public abstract class Tour {

    /** Nombre de quilles au départ d'un tour. */
    protected static final int NOMBRE_DE_QUILLES = 10;

    /** Nombre de quilles abattues à chaque lancer de ce tour. */
    protected final List<Integer> lancers = new ArrayList<>();

    /** Tour qui suit celui-ci (null pour le dernier tour). */
    private Tour suivant;

    /**
     * Définit le tour suivant.
     *
     * @param suivant le tour qui suit celui-ci
     */
    public void setSuivant(Tour suivant) {
        this.suivant = suivant;
    }

    /**
     * Enregistre un lancer dans ce tour.
     *
     * @param nombreDeQuillesAbattues quilles abattues par ce lancer
     * @throws IllegalArgumentException si le nombre est impossible
     * @throws IllegalStateException    si le tour est déjà terminé
     */
    public void enregistreLancer(int nombreDeQuillesAbattues) {
        if (estTermine()) {
            throw new IllegalStateException("Le tour est déjà terminé");
        }
        if (nombreDeQuillesAbattues < 0 || nombreDeQuillesAbattues > quillesDebout()) {
            throw new IllegalArgumentException(
                "Nombre de quilles invalide : " + nombreDeQuillesAbattues);
        }
        lancers.add(nombreDeQuillesAbattues);
    }

    /**
     * @return vrai si plus aucun lancer n'est possible dans ce tour
     */
    public abstract boolean estTermine();

    /**
     * @return le nombre de quilles encore debout avant le prochain lancer
     */
    protected abstract int quillesDebout();

    /**
     * @return les points rapportés par ce tour (bonus inclus, lancers à venir comptés 0)
     */
    public abstract int score();

    /**
     * @return le nombre de lancers déjà effectués dans ce tour
     */
    public int nombreDeLancers() {
        return lancers.size();
    }

    /**
     * @return la somme des quilles abattues par les lancers de ce tour
     */
    protected int quillesAbattues() {
        int total = 0;
        for (int quilles : lancers) {
            total += quilles;
        }
        return total;
    }

    /**
     * Donne les n prochains lancers à partir de ce tour (celui-ci compris),
     * en passant aux tours suivants si besoin. Peut en renvoyer moins de n
     * si ces lancers n'ont pas encore eu lieu.
     *
     * @param n nombre de lancers souhaités
     * @return la liste des lancers trouvés
     */
    protected List<Integer> prochainsLancers(int n) {
        List<Integer> resultat = new ArrayList<>();
        for (int i = 0; i < lancers.size() && resultat.size() < n; i++) {
            resultat.add(lancers.get(i));
        }
        if (resultat.size() < n && suivant != null) {
            resultat.addAll(suivant.prochainsLancers(n - resultat.size()));
        }
        return resultat;
    }

    /**
     * Somme des n lancers qui suivent ce tour (bonus de spare ou de strike).
     *
     * @param n nombre de lancers à additionner
     * @return la somme, les lancers pas encore joués comptant 0
     */
    protected int bonus(int n) {
        int total = 0;
        if (suivant != null) {
            for (int quilles : suivant.prochainsLancers(n)) {
                total += quilles;
            }
        }
        return total;
    }
}