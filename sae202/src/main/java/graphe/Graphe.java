package graphe;

import java.util.Optional;
import java.util.Set;

/**
 * Interface représentant un graphe orienté dont les sommets sont des chaînes
 * de caractères et dont les arêtes peuvent porter une étiquette optionnelle.
 */
public interface Graphe {

    /**
     * Ajoute un sommet au graphe. Sans effet si le sommet existe déjà.
     *
     * @param sommet le nom du sommet (non null)
     */
    void ajouterSommet(String sommet);

    /**
     * Ajoute une arête orientée sans étiquette entre src et dst.
     * Les sommets sont créés s'ils n'existent pas encore.
     *
     * @param src  sommet source
     * @param dst  sommet destination
     */
    void ajouterArete(String src, String dst);

    /**
     * Ajoute une arête orientée avec étiquette entre src et dst.
     * Les sommets sont créés s'ils n'existent pas encore.
     *
     * @param src      sommet source
     * @param dst      sommet destination
     * @param etiquette étiquette de l'arête (ex : "create")
     */
    void ajouterArete(String src, String dst, String etiquette);

    /**
     * Retourne l'ensemble de tous les sommets du graphe.
     */
    Set<String> getSommets();

    /**
     * Retourne l'ensemble des voisins directs (successeurs) d'un sommet.
     *
     * @param sommet le sommet dont on veut les voisins
     * @return ensemble des sommets destination des arêtes sortantes de sommet
     * @throws IllegalArgumentException si le sommet n'existe pas
     */
    Set<String> getVoisins(String sommet);

    /**
     * Indique si un sommet appartient au graphe.
     */
    boolean contientSommet(String sommet);

    /**
     * Indique si une arête orientée existe entre src et dst.
     */
    boolean contientArete(String src, String dst);

    /**
     * Retourne l'étiquette de l'arête src → dst si elle existe.
     *
     * @return Optional contenant l'étiquette, ou vide si l'arête n'a pas d'étiquette ou n'existe pas
     */
    Optional<String> getEtiquette(String src, String dst);

    /** Nombre de sommets. */
    int nbSommets();

    /** Nombre d'arêtes. */
    int nbAretes();
}

