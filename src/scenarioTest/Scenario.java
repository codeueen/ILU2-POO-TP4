
package scenarioTest;

import personnages.Gaulois;
import produits.Poisson;
import produits.Produit;
import produits.Sanglier;
import villagegaulois.Etal;
import villagegaulois.IEtal;
import villagegaulois.IVillage;

public class Scenario {

    public static void main(String[] args) {

        IVillage village = new IVillage() {

            private IEtal[] etals = new IEtal[3];

            @Override
            public <P extends Produit> boolean installerVendeur(
                    Etal<P> etal, Gaulois vendeur, P[] produit, int prix) {

                etal.installerVendeur(vendeur, produit, prix);

                for (int i = 0; i < etals.length; i++) {
                    if (etals[i] == null) {
                        etals[i] = etal;
                        return true;
                    }
                }
                return false;
            }

            @Override
            public void acheterProduit(String produit, int quantiteSouhaitee) {

                for (IEtal etal : etals) {
                    if (etal != null && quantiteSouhaitee > 0) {

                        int quantite = etal.contientProduit(
                                produit, quantiteSouhaitee);

                        if (quantite > 0) {
                            int prixTotal = etal.acheterProduit(quantite);

                            System.out.println("Achat de " + quantite + " "
                                    + produit + " pour " + prixTotal + " sous.");

                            quantiteSouhaitee -= quantite;
                        }
                    }
                }
            }

            @Override
            public String toString() {
                String resultat = "";

                for (IEtal etal : etals) {
                    if (etal != null) {
                        resultat += etal.etatEtal() + "\n";
                    }
                }

                return resultat;
            }
        };

        // Création des Gaulois
        Gaulois ordralfabetix = new Gaulois("Ordralfabétix", 9);
        Gaulois obelix = new Gaulois("Obélix", 20);
        Gaulois asterix = new Gaulois("Astérix", 6);

        // Création des étals
        Etal<Sanglier> etalAsterix = new Etal<>();
        Etal<Sanglier> etalObelix = new Etal<>();
        Etal<Poisson> etalOrdralfabetix = new Etal<>();

        // Création des sangliers
        Sanglier sanglier1 = new Sanglier(200, obelix);
        Sanglier sanglier2 = new Sanglier(150, obelix);
        Sanglier sanglier3 = new Sanglier(100, asterix);
        Sanglier sanglier4 = new Sanglier(50, asterix);

        // Tableau des sangliers d'Astérix
        Sanglier[] sangliersAsterix = {
            sanglier3, sanglier4
        };

        // Tableau des sangliers d'Obélix
        Sanglier[] sangliersObelix = {
            sanglier2, sanglier1
        };

        // Création du poisson
        Poisson poisson1 = new Poisson("mardi");
        Poisson[] poissons = {
            poisson1
        };

        // Installation des vendeurs
        village.installerVendeur(etalAsterix, asterix, sangliersAsterix, 10);
        village.installerVendeur(etalObelix, obelix, sangliersObelix, 8);
        village.installerVendeur(etalOrdralfabetix, ordralfabetix, poissons, 5);

        // Affichage du village avant les achats
        System.out.println(village);

        // Achat de trois sangliers
        village.acheterProduit("sanglier", 3);

        // Affichage du village après les achats
        System.out.println(village);
    }
}
