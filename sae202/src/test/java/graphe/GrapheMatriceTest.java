package graphe;

/**
 * Tests de l'implémentation par matrice d'adjacence.
 * Hérite de tous les tests communs définis dans GrapheTest.
 */
public class GrapheMatriceTest extends GrapheTest {

    @Override
    protected Graphe creerGraphe() {
        return new GrapheMatrice();
    }
}

