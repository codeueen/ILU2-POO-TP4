
package produits;

import personnages.Gaulois;

public class Sanglier extends Produit {

    private int poids;
    private Gaulois chasseur;

    public Sanglier(int poids, Gaulois chasseur) {
        super("sanglier", Unite.KILOGRAMME);
        this.poids = poids;
        this.chasseur = chasseur;
    }

    public int getPoids() {
        return poids;
    }

    public Gaulois getChasseur() {
        return chasseur;
    }

    @Override
    public String decrireProduit() {
        return "sanglier de " + poids + " kg chassé par "
                + chasseur.getNom() + ".";
    }

    @Override
    public int calculerPrix(int prixUnitaire) {
        return poids * prixUnitaire;
    }
}
