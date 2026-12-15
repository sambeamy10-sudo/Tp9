package bowling;

import java.util.ArrayList;
import java.util.List;

/**
 * Une partie de bowling pour un seul joueur : 10 tours,
 * dont les 9 premiers sont des {@link TourNormal} et le dernier un {@link DernierTour}.
 */
public class PartieMonoJoueur {

    /** Nombre de tours d'une partie. */
    private static final int NOMBRE_DE_TOURS = 10;

    private final List<Tour> tours = new ArrayList<>();

    /** Indice (à partir de 0) du tour en cours. */
    private int indiceTourCourant = 0;

    /**
     * Constructeur : crée les 10 tours et les chaîne entre eux.
     */
    public PartieMonoJoueur() {
        for (int i = 0; i < NOMBRE_DE_TOURS - 1; i++) {
            tours.add(new TourNormal());
        }
        tours.add(new DernierTour());
        for (int i = 0; i < NOMBRE_DE_TOURS - 1; i++) {
            tours.get(i).setSuivant(tours.get(i + 1));
        }
    }

    /**
     * Enregistre le résultat d'un lancer du joueur.
     *
     * @param nombreDeQuillesAbattues nombre de quilles abattues par ce lancer
     * @return vrai si le joueur doit lancer à nouveau dans le tour courant,
     *         faux si le tour est terminé (ou la partie)
     * @throws IllegalStateException    si la partie est terminée
     * @throws IllegalArgumentException si le nombre de quilles est impossible
     */
    public boolean enregistreLancer(int nombreDeQuillesAbattues) {
        if (estTerminee()) {
            throw new IllegalStateException("La partie est terminée");
        }
        Tour tour = tours.get(indiceTourCourant);
        tour.enregistreLancer(nombreDeQuillesAbattues);
        if (tour.estTermine()) {
            indiceTourCourant++;
            return false;
        }
        return true;
    }

    /**
     * @return le score total à ce point de la partie
     *         (les lancers à venir sont considérés comme abattant 0 quille)
     */
    public int score() {
        int total = 0;
        for (Tour tour : tours) {
            total += tour.score();
        }
        return total;
    }

    /**
     * @return vrai si les 10 tours sont terminés
     */
    public boolean estTerminee() {
        return indiceTourCourant >= NOMBRE_DE_TOURS;
    }

    /**
     * @return le numéro du tour courant (1 à 10), ou 0 si la partie est terminée
     */
    public int numeroTourCourant() {
        return estTerminee() ? 0 : indiceTourCourant + 1;
    }

    /**
     * @return le numéro du prochain lancer dans le tour courant (1, 2 ou 3),
     *         ou 0 si la partie est terminée
     */
    public int numeroProchainLancer() {
        return estTerminee() ? 0 : tours.get(indiceTourCourant).nombreDeLancers() + 1;
    }
}