package fr.microboutique;

import fr.microboutique.modele.Produit;

public class Main {
    public static void main(String[] args) {
        Produit p1 = new Produit("P01", "Cahier A4", 3.50, 20);
        Produit p2 = new Produit("P02", "Stylo bleu", 1.20, 50);

        System.out.println(p1);
        System.out.println(p2);

        p1.diminuerStock(5);
        System.out.println("Après baisse de stock : " + p1);
    }

}
