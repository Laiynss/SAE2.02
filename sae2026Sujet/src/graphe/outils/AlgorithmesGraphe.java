package graphe.outils;

import graphe.modele.IEntite;
import graphe.modele.IGraphe;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;

import java.util.HashSet;
import java.util.Set;

public final class AlgorithmesGraphe {

    private AlgorithmesGraphe() {
    }

    /**
     * Retourne les entites qui dependent directement de la cible
     * via une seule arete de dependance statique.
     *
     * La relation CONTIENT n'est pas prise en compte.
     */
    public static Set<IEntite> dependantsDirects(IGraphe graphe, IEntite cible) {
        Set<IEntite> resultat = new HashSet<>();
        for (RelationEntrante rel : graphe.relationsEntrantes(cible)) {
            if (rel.nature().estDependanceStatique()) {
                resultat.add(rel.source());
            }
        }
        return resultat;
    }

    /**
     * Retourne les dependants directs de la cible, puis remonte par contenance :
     * - a travers les types contenants eventuels ;
     * - jusqu'au premier paquetage rencontre, inclus ;
     * - sans jamais remonter au-dela de ce premier paquetage ;
     * - sans erreur si aucun paquetage englobant n'existe.
     */
    public static Set<IEntite> dependantsElargis(IGraphe graphe, IEntite cible) {
        Set<IEntite> directs = dependantsDirects(graphe, cible);
        Set<IEntite> resultat = new HashSet<>(directs);

        for (IEntite d : directs) {
            remonterParContenance(graphe, d, resultat);
        }
        return resultat;
    }

    /**
     * Remonte par les relations CONTIENT entrantes : pour chaque entite X telle
     * que X CONTIENT entite, on ajoute X au resultat ; si X est encore un type
     * (classe / interface) on continue a remonter, sinon (X est un paquetage)
     * on s'arrete : c'est le premier paquetage englobant.
     */
    private static void remonterParContenance(IGraphe graphe,
                                              IEntite entite,
                                              Set<IEntite> resultat) {
        for (RelationEntrante rel : graphe.relationsEntrantes(entite)) {
            if (rel.nature() != NatureRelation.CONTIENT) {
                continue;
            }
            IEntite contenant = rel.source();
            if (!resultat.add(contenant)) {
                continue;
            }
            if (contenant.estType()) {
                remonterParContenance(graphe, contenant, resultat);
            }
        }
    }
}

