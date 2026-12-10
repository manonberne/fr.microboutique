package fr.microboutique;

import fr.microboutique.modele.Produit;
import fr.microboutique.catalogue.GestionnaireCatalogue;

public class Main {
    private static GestionnaireCatalogue recupererCatalogueDepuisMethodeA(){
        return GestionnaireCatalogue.getInstance();
    }

    private static GestionnaireCatalogue recupererCatalogueDepuisMethodeB(){
        return GestionnaireCatalogue.getInstance();
    }

    public static void main(String[] args) {

        GestionnaireCatalogue G1 = GestionnaireCatalogue.getInstance();
        GestionnaireCatalogue c1 = recupererCatalogueDepuisMethodeA();

        G1.ajouterProduit(new Produit("P01", "Cahier A4", 3.50, 20));
        G1.ajouterProduit(new Produit("P02", "Stylo bleu", 1.20, 50));


        System.out.println(G1.lister());
        System.out.println(G1.rechercherParId("P01"));
        System.out.println(G1.rechercherParId("P02"));

        GestionnaireCatalogue c2 = recupererCatalogueDepuisMethodeB();

        G1.rechercherParId("P01").diminuerStock(5);
        System.out.println("Après baisse de stock : " + G1.rechercherParId("P01"));

        System.out.println("Même instance ? " + (c1 == c2));

    }

}
