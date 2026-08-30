package graphe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Implémentation d'un graphe orienté par matrice d'adjacence.
 *
 * Structure interne :
 *   - indices : List<String>  associe un indice entier à chaque nom de sommet
 *   - matrice : List<List<String>>  tableau 2D dynamique
 *       matrice.get(i).get(j) == null   => pas d'arête de indices[i] vers indices[j]
 *       matrice.get(i).get(j) == ""     => arête sans étiquette
 *       matrice.get(i).get(j) == label  => arête avec étiquette label
 *
 * Complexités :
 *   ajouterSommet  : O(S)  (extension de la matrice)
 *   ajouterArete   : O(1)  (accès par indice)
 *   contientArete  : O(1)
 *   getVoisins     : O(S)
 *   nbAretes       : O(S²)
 */
public class GrapheMatrice implements Graphe {

    private final List<String> indices;          // indices.get(i) = nom du i-ème sommet
    private final List<List<String>> matrice;    // matrice[i][j] = étiquette ou null

    public GrapheMatrice() {
        indices = new ArrayList<>();
        matrice = new ArrayList<>();
    }

    // -------- méthodes internes --------

    private int indexOf(String sommet) {
        return indices.indexOf(sommet);
    }

    private void etendreMatrice(int nouvelleTaille) {
        // Ajouter une nouvelle colonne null à chaque ligne existante
        for (List<String> ligne : matrice) {
            ligne.add(null);
        }
        // Ajouter une nouvelle ligne entièrement à null
        List<String> nouvelleLigne = new ArrayList<>(Collections.nCopies(nouvelleTaille, null));
        matrice.add(nouvelleLigne);
    }

    // -------- interface Graphe --------

    @Override
    public void ajouterSommet(String sommet) {
        if (sommet == null) throw new IllegalArgumentException("Sommet null interdit");
        if (indices.contains(sommet)) return;
        indices.add(sommet);
        etendreMatrice(indices.size());
    }

    @Override
    public void ajouterArete(String src, String dst) {
        ajouterArete(src, dst, null);
    }

    @Override
    public void ajouterArete(String src, String dst, String etiquette) {
        ajouterSommet(src);
        ajouterSommet(dst);
        int i = indexOf(src);
        int j = indexOf(dst);
        // On distingue "pas d'arête" (null) de "arête sans étiquette" (chaîne vide)
        matrice.get(i).set(j, etiquette == null ? "" : etiquette);
    }

    @Override
    public Set<String> getSommets() {
        return Collections.unmodifiableSet(new HashSet<>(indices));
    }

    @Override
    public Set<String> getVoisins(String sommet) {
        int i = indexOf(sommet);
        if (i == -1) throw new IllegalArgumentException("Sommet inexistant : " + sommet);
        Set<String> voisins = new HashSet<>();
        List<String> ligne = matrice.get(i);
        for (int j = 0; j < ligne.size(); j++) {
            if (ligne.get(j) != null) {
                voisins.add(indices.get(j));
            }
        }
        return voisins;
    }

    @Override
    public boolean contientSommet(String sommet) {
        return indices.contains(sommet);
    }

    @Override
    public boolean contientArete(String src, String dst) {
        int i = indexOf(src);
        int j = indexOf(dst);
        if (i == -1 || j == -1) return false;
        return matrice.get(i).get(j) != null;
    }

    @Override
    public Optional<String> getEtiquette(String src, String dst) {
        if (!contientArete(src, dst)) return Optional.empty();
        int i = indexOf(src);
        int j = indexOf(dst);
        String val = matrice.get(i).get(j);
        // "" signifie arête sans étiquette => Optional vide
        return val.isEmpty() ? Optional.empty() : Optional.of(val);
    }

    @Override
    public int nbSommets() {
        return indices.size();
    }

    @Override
    public int nbAretes() {
        int count = 0;
        for (List<String> ligne : matrice) {
            for (String cell : ligne) {
                if (cell != null) count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("GrapheMatrice {\n");
        int n = indices.size();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                String val = matrice.get(i).get(j);
                if (val != null) {
                    sb.append("  ").append(indices.get(i))
                      .append(" -> ").append(indices.get(j));
                    if (!val.isEmpty()) sb.append(" [").append(val).append("]");
                    sb.append("\n");
                }
            }
        }
        sb.append("}");
        return sb.toString();
    }
}

