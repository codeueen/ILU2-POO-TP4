
package produits;

public class Poisson extends Produit {

    private String datePeche;

    public Poisson(String datePeche) {
        super("poisson", Unite.PIECE);
        this.datePeche = datePeche;
    }

    public String getDatePeche() {
        return datePeche;
    }

    @Override
    public String decrireProduit() {
        return "poisson pêché " + datePeche + ".";
    }

    @Override
    public int calculerPrix(int prixUnitaire) {
        return prixUnitaire;
    }
}
