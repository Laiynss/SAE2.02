package graphe;

/**
 * Tests de l'implémentation par liste d'adjacence.
 * Hérite de tous les tests communs définis dans GrapheTest.
 */
public class GrapheListeAdjTest extends GrapheTest {

    @Override
    protected Graphe creerGraphe() {
        return new GrapheListeAdj();
    }
}

