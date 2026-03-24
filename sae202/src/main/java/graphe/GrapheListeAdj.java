package graphe;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Implémentation d'un graphe orienté par liste d'adjacence.
 *
 * Structure interne :
 *   adjacence : Map<String, Map<String, String>>
 *     - clé externe  : sommet source
 *     - clé interne  : sommet destination
 *     - valeur       : étiquette de l'arête (null si absente)
 *
 * Complexités :
 *   ajouterSommet  : O(1)
 *   ajouterArete   : O(1)
 *   contientArete  : O(1)
 *   getVoisins     : O(1)
 *   nbAretes       : O(S) avec S = nb sommets
 */
public class GrapheListeAdj implements Graphe {

    // adjacence.get(src).get(dst) == null  => arête sans étiquette
    // adjacence.get(src).get(dst) == label => arête avec étiquette label
    // dst absent de adjacence.get(src)     => pas d'arête
    private final Map<String, Map<String, String>> adjacence;

    public GrapheListeAdj() {
        adjacence = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String sommet) {
        if (sommet == null) throw new IllegalArgumentException("Sommet null interdit");
        adjacence.putIfAbsent(sommet, new HashMap<>());
    }

    @Override
    public void ajouterArete(String src, String dst) {
        ajouterArete(src, dst, null);
    }

    @Override
    public void ajouterArete(String src, String dst, String etiquette) {
        ajouterSommet(src);
        ajouterSommet(dst);
        adjacence.get(src).put(dst, etiquette);
    }

    @Override
    public Set<String> getSommets() {
        return Collections.unmodifiableSet(adjacence.keySet());
    }

    @Override
    public Set<String> getVoisins(String sommet) {
        if (!adjacence.containsKey(sommet))
            throw new IllegalArgumentException("Sommet inexistant : " + sommet);
        return Collections.unmodifiableSet(adjacence.get(sommet).keySet());
    }

    @Override
    public boolean contientSommet(String sommet) {
        return adjacence.containsKey(sommet);
    }

    @Override
    public boolean contientArete(String src, String dst) {
        return adjacence.containsKey(src) && adjacence.get(src).containsKey(dst);
    }

    @Override
    public Optional<String> getEtiquette(String src, String dst) {
        if (!contientArete(src, dst)) return Optional.empty();
        return Optional.ofNullable(adjacence.get(src).get(dst));
    }

    @Override
    public int nbSommets() {
        return adjacence.size();
    }

    @Override
    public int nbAretes() {
        return adjacence.values().stream().mapToInt(Map::size).sum();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("GrapheListeAdj {\n");
        for (Map.Entry<String, Map<String, String>> entry : adjacence.entrySet()) {
            String src = entry.getKey();
            for (Map.Entry<String, String> arete : entry.getValue().entrySet()) {
                String dst = entry.getKey();
                String label = arete.getValue();
                sb.append("  ").append(src).append(" -> ").append(arete.getKey());
                if (label != null) sb.append(" [").append(label).append("]");
                sb.append("\n");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
