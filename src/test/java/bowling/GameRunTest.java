package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameRunTest {

	private PartieMonoJoueur partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMonoJoueur();
	}

	@Test
	void testBeginGame() {
		assertEquals(1, partie.numeroTourCourant(),
				"On doit commencer au tour n°1");
		assertEquals(1, partie.numeroProchainLancer(),
				"On doit commencer à la boule n°1");
	}

	@Test
	void passeAuTourSuivant() {
		assertTrue(partie.enregistreLancer(1), "Premier lancer, le tour continue");
		assertFalse(partie.enregistreLancer(1), "Deuxième lancer, le tour est fini");
		assertEquals(2, partie.numeroTourCourant(), "On doit être au tour n°2");
		assertEquals(1, partie.numeroProchainLancer(), "On doit être à la boule n°1");
	}

	@Test
	void testAllOnes() {
		lancerPlusieurs(20, 1);
		assertEquals(0, partie.numeroTourCourant(),
				"On a fini, le n° de tour doit être 0");
		assertTrue(partie.estTerminee(),
				"Le jeu doit être terminé");
	}

	@Test
	void testOneSpare() {
		faireUnSpare();
		assertEquals(2, partie.numeroTourCourant(),
				"On a fini le premier tour, le n° de tour doit être 2");
		assertEquals(1, partie.numeroProchainLancer(),
				"On doit commencer le tour à la boule n°1");
	}

	@Test
	void testOneStrike() {
		faireUnStrike();

		assertEquals(2, partie.numeroTourCourant(),
				"On a fini le premier tour, le n° de tour doit être 2");
		assertEquals(1, partie.numeroProchainLancer(),
				"On doit commencer le tour à la boule n°1");
	}

	/**
	 * Pas plus de 20 boules dans un jeu
	 */
	@Test
	void unLancerDeTrop() {
		lancerPlusieurs(20, 0); // Le jeu est fini

		assertThrows(IllegalStateException.class, () -> {
			// On doit avoir une exception
			partie.enregistreLancer(0);
		}, "Le jeu est fini, on doit avoir une exception");
	}

	@Test
	void unSpareNeTermineQuAuDeuxiemeLancer() {
		assertTrue(partie.enregistreLancer(7), "Premier lancer, le tour continue");
		assertEquals(2, partie.numeroProchainLancer(), "On doit être à la boule n°2");
		assertFalse(partie.enregistreLancer(3), "Spare, le tour est fini");
	}

	@Test
	void unStrikeTermineLeTourEnUnLancer() {
		assertFalse(partie.enregistreLancer(10), "Strike, le tour est fini");
	}

	@Test
	void refuseUnNombreNegatif() {
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(-1));
	}

	@Test
	void refuseUnNombreSuperieurADix() {
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(11));
	}

	@Test
	void refuseUnDeuxiemeLancerQuiDepasseLesQuillesRestantes() {
		partie.enregistreLancer(6);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(5));
		// le lancer refusé n'a pas été enregistré
		assertEquals(1, partie.numeroTourCourant(), "On doit être toujours au tour n°1");
		assertEquals(2, partie.numeroProchainLancer(), "On doit être toujours à la boule n°2");
	}

	@Test
	void dernierTourSansBonusFinitApresDeuxLancers() {
		lancerPlusieurs(18, 0);
		assertEquals(10, partie.numeroTourCourant(), "On doit être au tour n°10");
		assertTrue(partie.enregistreLancer(3), "Premier lancer, le tour continue");
		assertFalse(partie.enregistreLancer(4), "Pas de bonus, la partie est finie");
		assertTrue(partie.estTerminee());
	}

	@Test
	void dernierTourAvecSpareDonneTroisLancers() {
		lancerPlusieurs(18, 0);
		partie.enregistreLancer(6);
		assertTrue(partie.enregistreLancer(4), "Spare, un lancer en plus");
		assertEquals(3, partie.numeroProchainLancer(), "On doit être à la boule n°3");
		assertFalse(partie.estTerminee());
		assertFalse(partie.enregistreLancer(5), "Dernier lancer, la partie est finie");
		assertTrue(partie.estTerminee());
	}

	@Test
	void dernierTourAvecStrikeDonneTroisLancers() {
		lancerPlusieurs(18, 0);
		assertTrue(partie.enregistreLancer(10), "Strike, deux lancers en plus");
		assertTrue(partie.enregistreLancer(10), "Un lancer en plus");
		assertFalse(partie.enregistreLancer(10), "Dernier lancer, la partie est finie");
		assertTrue(partie.estTerminee());
	}

	@Test
	void dernierTourApresStrikeLesQuillesSontRemisesEnPlace() {
		lancerPlusieurs(18, 0);
		partie.enregistreLancer(10);
		partie.enregistreLancer(3);
		// il ne reste que 7 quilles debout
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(8));
		assertFalse(partie.enregistreLancer(7));
		assertTrue(partie.estTerminee());
	}

	@Test
	void quandLaPartieEstFinieLesNumerosValentZero() {
		lancerPlusieurs(20, 0);
		assertEquals(0, partie.numeroTourCourant());
		assertEquals(0, partie.numeroProchainLancer());
	}

	// Quelques methodes utilitaires pour faciliter l'écriture des tests
	private boolean lancerPlusieurs(int n, int quilles) {
		boolean leTourcontinue = false;
		for (int i = 0; i < n; i++) {
			leTourcontinue = partie.enregistreLancer(quilles);
		}
		return leTourcontinue;
	}

	private void faireUnSpare() {
		partie.enregistreLancer(7);
		partie.enregistreLancer(3);
	}

	private void faireUnStrike() {
		partie.enregistreLancer(10);
	}

}