
package scenarioTest;

import personnages.Gaulois;
import produits.Poisson;
import produits.Sanglier;
import villagegaulois.Etal;
import villagegaulois.IEtal;

public class ScenarioTest {

    public static void acheterProduit(
            IEtal[] marche, String produit, int quantiteSouhaitee) {

        int quantiteRestante = quantiteSouhaitee;

        for (int i = 0; i < marche.length && quantiteRestante != 0; i++) {

            IEtal etal = marche[i];

            int quantiteDisponible =
                    etal.contientProduit(produit, quantiteRestante);

            if (quantiteDisponible != 0) {

                int prix = etal.acheterProduit(quantiteDisponible);

                String chaineProduit =
                        accorderNomProduit(produit, quantiteDisponible);

                System.out.println("A l'étal n° " + (i + 1)
                        + ", j'achete " + quantiteDisponible + " "
                        + chaineProduit + " et je paye " + prix + " sous.");

                quantiteRestante -= quantiteDisponible;
            }
        }

        String chaineProduit =
                accorderNomProduit(produit, quantiteSouhaitee);

        System.out.println("Je voulais " + quantiteSouhaitee + " "
                + chaineProduit + ", j'en ai acheté "
                + (quantiteSouhaitee - quantiteRestante) + ".");
    }

    private static String accorderNomProduit(
            String produit, int quantiteSouhaitee) {

        String chaineProduit = produit;

        if (quantiteSouhaitee > 1) {
            chaineProduit = produit + "s";
        }

        return chaineProduit;
    }

    public static void main(String[] args) {

        // Création des Gaulois
        Gaulois ordralfabetix = new Gaulois("Ordralfabétix", 9);
        Gaulois obelix = new Gaulois("Obélix", 20);
        Gaulois asterix = new Gaulois("Asterix", 6);

        // Création des sangliers
        Sanglier sanglier1 = new Sanglier(200, obelix);
        Sanglier sanglier2 = new Sanglier(150, obelix);
        Sanglier sanglier3 = new Sanglier(100, asterix);
        Sanglier sanglier4 = new Sanglier(50, asterix);

        Sanglier[] sangliersObelix = {sanglier1, sanglier2};
        Sanglier[] sangliersAsterix = {sanglier4, sanglier3};

        // Création du poisson
        Poisson poisson1 = new Poisson("lundi");
        Poisson[] poissons = {poisson1};

        // Création des étals
        Etal<Sanglier> etalSanglier1 = new Etal<>();
        Etal<Sanglier> etalSanglier2 = new Etal<>();
        Etal<Poisson> etalPoisson = new Etal<>();

        // Installation des vendeurs
        etalSanglier1.installerVendeur(obelix, sangliersObelix, 8);
        etalSanglier2.installerVendeur(asterix, sangliersAsterix, 10);
        etalPoisson.installerVendeur(ordralfabetix, poissons, 7);

        // Création du marché
        IEtal[] marche = new IEtal[3];

        marche[0] = etalSanglier1;
        marche[1] = etalSanglier2;
        marche[2] = etalPoisson;

        // Affichage des étals avant les achats
        for (IEtal etal : marche) {
            System.out.println(etal.etatEtal());
        }

        // Achat de trois sangliers
        acheterProduit(marche, "sanglier", 3);

        // Affichage des étals après les achats
        for (IEtal etal : marche) {
            System.out.println(etal.etatEtal());
        }
    }
}
