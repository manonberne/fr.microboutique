package fr.microboutique.modele;

public class Produit {

    private String id;
    private String nom;
    private double prix;
    private int quantiteStock;

    public Produit(String id, String nom, double prix, int quantiteStock) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.quantiteStock = quantiteStock;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(int quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public void diminuerStock(int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité à retirer doit être positive.");
        }
        if (quantite > this.quantiteStock) {
            throw new IllegalStateException("Stock insuffisant : disponible = " + this.quantiteStock + ", demandé = " + quantite);
        }
        this.quantiteStock -= quantite;
    }

    @Override
    public String toString() {
        return "Produit{" + id + ", " + nom + ", prix=" + prix + ", quantiteStock=" + quantiteStock + "}";
    }
}
