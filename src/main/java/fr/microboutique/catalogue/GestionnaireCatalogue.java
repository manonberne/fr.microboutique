package fr.microboutique.catalogue;

import fr.microboutique.modele.Produit;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class GestionnaireCatalogue {

    private static GestionnaireCatalogue instance;
    private final Map<String, Produit> produits = new HashMap<>();

    private GestionnaireCatalogue() { }

    public static synchronized GestionnaireCatalogue getInstance() {
        if (instance == null) {
            instance = new GestionnaireCatalogue();
        }
        return instance;
    }

    public void ajouterProduit(Produit produit) {
        if (produit == null) {
            throw new IllegalArgumentException("Le produit ne peut pas être null.");
        }
        if (produit.getId() == null || produit.getId().isBlank()) {
            throw new IllegalArgumentException("L'identifiant du produit ne peut pas être null ou vide.");
        }
        produits.put(produit.getId(), produit);
    }

    public Produit rechercherParId(String id) {
        if (id == null) {
            return null;
        }
        return produits.get(id);
    }

    public void mettreAJourStock(String id, int nouvelleQuantite) {
        if (nouvelleQuantite < 0) {
            throw new IllegalArgumentException("La nouvelle quantité ne peut pas être négative.");
        }
        Produit produit = produits.get(id);
        if (produit == null) {
            throw new IllegalArgumentException("Produit introuvable pour l'id : " + id);
        }
        produit.setQuantiteStock(nouvelleQuantite);
    }

    public Collection<Produit> lister() {
        List<Produit> copie = new ArrayList<>(produits.values());
        return copie;
    }
}
