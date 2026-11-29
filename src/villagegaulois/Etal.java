
package villagegaulois;

import personnages.Gaulois;
import produits.IProduit;

public class Etal<P extends IProduit> implements IEtal {

    private Gaulois vendeur;
    private P[] produits;
    private int nbProduit = 0;
    private int prix;
    private boolean etalOccupe = false;

    @Override
    public Gaulois getVendeur() {
        return vendeur;
    }

    public int getNbProduit() {
        return nbProduit;
    }

    public boolean isEtalOccupe() {
        return etalOccupe;
    }

    public void installerVendeur(Gaulois vendeur, P[] produits, int prix) {
        this.vendeur = vendeur;
        this.produits = produits;
        this.prix = prix;
        this.nbProduit = produits.length;
        this.etalOccupe = true;
    }

    @Override
    public int contientProduit(String produit, int quantiteSouhaitee) {

        int quantiteAVendre = 0;

        if (nbProduit != 0 && produits[0].getNom().equals(produit)) {
            if (nbProduit >= quantiteSouhaitee) {
                quantiteAVendre = quantiteSouhaitee;
            } else {
                quantiteAVendre = nbProduit;
            }
        }

        return quantiteAVendre;
    }

    @Override
    public int acheterProduit(int quantiteSouhaitee) {

        int prixPaye = 0;
        int quantiteAchetee = Math.min(nbProduit, quantiteSouhaitee);

        for (int i = 0; i < quantiteAchetee; i++) {
            prixPaye += produits[i].calculerPrix(prix);
        }

        // Retirer les produits achetés
        for (int i = quantiteAchetee; i < nbProduit; i++) {
            produits[i - quantiteAchetee] = produits[i];
        }

        nbProduit -= quantiteAchetee;

        return prixPaye;
    }

    @Override
    public String etatEtal() {

        StringBuilder chaine = new StringBuilder("Le vendeur ");

        chaine.append(vendeur.getNom());

        if (nbProduit > 0) {

            chaine.append(" vend ");
            chaine.append(nbProduit);
            chaine.append(" ");
            chaine.append(produits[0].getNom());

            if (nbProduit > 1) {
                chaine.append("s");
            }

            chaine.append(" : ");

            for (int i = 0; i < nbProduit; i++) {
                chaine.append("\n- un ");
                chaine.append(produits[i].decrireProduit());
            }

            chaine.append("\nChaque produit est vendu au prix de ");
            chaine.append(prix);
            chaine.append(" sous.");

        } else {
            chaine.append(" n'a plus rien à vendre.");
        }

        chaine.append("\n");

        return chaine.toString();
    }
}
