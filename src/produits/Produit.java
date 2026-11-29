
package produits;

public abstract class Produit implements IProduit {

    private String nom;
    private Unite unite;

    public Produit(String nom, Unite unite) {
        this.nom = nom;
        this.unite = unite;
    }

    @Override
    public String getNom() {
        return nom;
    }

    public Unite getUnite() {
        return unite;
    }

    @Override
    public String decrireProduit() {
        return nom + " vendu par " + unite.getSymbole();
    }

    @Override
    public abstract int calculerPrix(int prixUnitaire);
}
