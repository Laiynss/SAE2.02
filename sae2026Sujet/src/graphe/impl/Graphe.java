package graphe.impl;

import graphe.modele.IEntite;
import graphe.modele.IGraphe;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;
import graphe.modele.RelationSortante;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Implementation de IGraphe par listes d'adjacence (HashMap).
 * Stocke les entites du graphe ainsi que les relations sortantes et
 * entrantes pour chaque entite, de facon a repondre en O(1) aux requetes.
 */
public class Graphe implements IGraphe {

    private final Set<IEntite> entites = new HashSet<>();
    private final Map<IEntite, Set<RelationSortante>> sortantesParSource = new HashMap<>();
    private final Map<IEntite, Set<RelationEntrante>> entrantesParCible = new HashMap<>();

    @Override
    public boolean ajouterEntite(IEntite entite) {
        return entites.add(entite);
    }

    @Override
    public boolean ajouterRelation(IEntite source, IEntite cible, NatureRelation nature) {
        entites.add(source);
        entites.add(cible);

        RelationSortante rs = new RelationSortante(cible, nature);
        RelationEntrante re = new RelationEntrante(source, nature);

        boolean ajouteeSortante = sortantesParSource
                .computeIfAbsent(source, k -> new HashSet<>())
                .add(rs);
        entrantesParCible
                .computeIfAbsent(cible, k -> new HashSet<>())
                .add(re);

        return ajouteeSortante;
    }

    @Override
    public Set<IEntite> entites() {
        return Collections.unmodifiableSet(entites);
    }

    @Override
    public Set<RelationSortante> relationsSortantes(IEntite source) {
        Set<RelationSortante> s = sortantesParSource.get(source);
        if (s == null) return Collections.emptySet();
        return Collections.unmodifiableSet(s);
    }

    @Override
    public Set<RelationEntrante> relationsEntrantes(IEntite cible) {
        Set<RelationEntrante> s = entrantesParCible.get(cible);
        if (s == null) return Collections.emptySet();
        return Collections.unmodifiableSet(s);
    }
}

