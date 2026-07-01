package graphe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests communs aux deux implémentations de Graphe.
 * Chaque sous-classe fournit l'instance concrète via creerGraphe().
 */
public abstract class GrapheTest {

    protected Graphe g;

    /** Fournit une instance vide de l'implémentation testée. */
    protected abstract Graphe creerGraphe();

    @BeforeEach
    void setUp() {
        g = creerGraphe();
    }

    // ===== ajouterSommet =====

    @Test
    void ajouterSommet_grapheVide_sommetPresent() {
        g.ajouterSommet("chenille.Anneau");
        assertTrue(g.contientSommet("chenille.Anneau"),
                "Le sommet doit être présent après ajout");
    }

    @Test
    void ajouterSommet_deuxFois_pasDeDuplique() {
        g.ajouterSommet("chenille.Anneau");
        g.ajouterSommet("chenille.Anneau");
        assertEquals(1, g.nbSommets(),
                "Un sommet ajouté deux fois ne doit compter qu'une fois");
    }

    @Test
    void ajouterSommet_null_leveException() {
        assertThrows(IllegalArgumentException.class, () -> g.ajouterSommet(null));
    }

    // ===== contientSommet =====

    @Test
    void contientSommet_sommetAbsent_retourneFaux() {
        assertFalse(g.contientSommet("chenille.Tete"),
                "Un sommet non ajouté ne doit pas être présent");
    }

    @Test
    void contientSommet_apresAjoutArete_sourceEtDestPresents() {
        g.ajouterArete("appli.AppliChenille", "chenille.Chenille");
        assertTrue(g.contientSommet("appli.AppliChenille"));
        assertTrue(g.contientSommet("chenille.Chenille"),
                "ajouterArete doit créer les sommets manquants");
    }

    // ===== ajouterArete / contientArete =====

    @Test
    void contientArete_areteAjoutee_retourneVrai() {
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        assertTrue(g.contientArete("chenille.Chenille", "chenille.Anneau"));
    }

    @Test
    void contientArete_sensInverse_retourneFaux() {
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        assertFalse(g.contientArete("chenille.Anneau", "chenille.Chenille"),
                "Le graphe est orienté : l'arête inverse ne doit pas exister");
    }

    @Test
    void contientArete_areteAbsente_retourneFaux() {
        g.ajouterSommet("chenille.Chenille");
        g.ajouterSommet("chenille.Tete");
        assertFalse(g.contientArete("chenille.Chenille", "chenille.Tete"));
    }

    @Test
    void contientArete_sommetInexistant_retourneFaux() {
        assertFalse(g.contientArete("X", "Y"),
                "Deux sommets inexistants ne forment pas une arête");
    }

    // ===== getEtiquette =====

    @Test
    void getEtiquette_avecEtiquette_retourneEtiquette() {
        g.ajouterArete("appli.AppliChenille", "chenille.Chenille", "create");
        Optional<String> label = g.getEtiquette("appli.AppliChenille", "chenille.Chenille");
        assertTrue(label.isPresent());
        assertEquals("create", label.get());
    }

    @Test
    void getEtiquette_sansEtiquette_retourneOptionalVide() {
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        Optional<String> label = g.getEtiquette("chenille.Chenille", "chenille.Anneau");
        assertTrue(label.isEmpty(),
                "Une arête sans étiquette doit retourner Optional.empty()");
    }

    @Test
    void getEtiquette_areteAbsente_retourneOptionalVide() {
        g.ajouterSommet("chenille.Anneau");
        g.ajouterSommet("chenille.Tete");
        assertTrue(g.getEtiquette("chenille.Anneau", "chenille.Tete").isEmpty());
    }

    // ===== getVoisins =====

    @Test
    void getVoisins_sommetSansArete_retourneEnsembleVide() {
        g.ajouterSommet("chenille.Tete");
        assertTrue(g.getVoisins("chenille.Tete").isEmpty());
    }

    @Test
    void getVoisins_sommetAvecDeuxVoisins_retourneLesDeuxVoisins() {
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        g.ajouterArete("chenille.Chenille", "chenille.Tete");
        Set<String> voisins = g.getVoisins("chenille.Chenille");
        assertEquals(Set.of("chenille.Anneau", "chenille.Tete"), voisins);
    }

    @Test
    void getVoisins_sommetInexistant_leveException() {
        assertThrows(IllegalArgumentException.class,
                () -> g.getVoisins("inexistant"));
    }

    // ===== nbSommets =====

    @Test
    void nbSommets_grapheVide_retourneZero() {
        assertEquals(0, g.nbSommets());
    }

    @Test
    void nbSommets_apresAjouts_retourneNombreCorrect() {
        g.ajouterSommet("chenille.Chenille");
        g.ajouterSommet("chenille.Anneau");
        g.ajouterSommet("chenille.Tete");
        assertEquals(3, g.nbSommets());
    }

    // ===== nbAretes =====

    @Test
    void nbAretes_grapheVide_retourneZero() {
        assertEquals(0, g.nbAretes());
    }

    @Test
    void nbAretes_apresAjoutsTroisAretes_retourneTrois() {
        g.ajouterArete("appli.AppliChenille", "chenille.Chenille", "create");
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        g.ajouterArete("chenille.Chenille", "chenille.Tete");
        assertEquals(3, g.nbAretes());
    }

    @Test
    void nbAretes_ajouterMemeAreteTwoFois_compteUneSeuleFois() {
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        assertEquals(1, g.nbAretes(),
                "La même arête ajoutée deux fois ne doit compter qu'une fois");
    }

    // ===== getSommets =====

    @Test
    void getSommets_grapheVide_retourneEnsembleVide() {
        assertTrue(g.getSommets().isEmpty());
    }

    @Test
    void getSommets_apresAjouts_contientTousLesSommets() {
        g.ajouterArete("appli.AppliChenille", "chenille.Chenille", "create");
        g.ajouterSommet("chenille.Tete");
        assertTrue(g.getSommets().containsAll(
                Set.of("appli.AppliChenille", "chenille.Chenille", "chenille.Tete")));
    }

    // ===== scénario intégration (diagramme chenille de la SAE) =====

    @Test
    void scenarioChenille_grapheComplet_toutesLesRelationsPresentes() {
        // Reproduit le diagramme de la Figure 1 du sujet
        g.ajouterArete("appli.AppliChenille", "chenille.Chenille", "create");
        g.ajouterArete("chenille.Chenille", "chenille.Anneau");
        g.ajouterArete("chenille.Chenille", "chenille.Tete");

        // 4 sommets : AppliChenille (paquetage appli) + Chenille, Anneau, Tete (paquetage chenille)
        assertEquals(4, g.nbSommets());
        assertEquals(3, g.nbAretes());
        assertTrue(g.contientArete("appli.AppliChenille", "chenille.Chenille"));
        assertEquals("create",
                g.getEtiquette("appli.AppliChenille", "chenille.Chenille").orElse(""));
        assertFalse(g.contientArete("chenille.Anneau", "chenille.Chenille"),
                "Le graphe est orienté");
    }
}

