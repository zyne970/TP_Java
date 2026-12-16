package gestionMagasin;

import java.util.ArrayList;

/**
 *
 * @author zineb mrani BDML3
 */

public class Panier {

    private ArrayList<Produit> produits;

public Panier(){
    this.produits = new ArrayList<Produit>();
}

public ArrayList<Produit> getProduits(){return produits;}

public void ajouterProduit(Produit produit){
    produits.add(produit);
}

public void supprimerProduit(Produit produit){
    produits.remove(produit);
}

public void afficherPanier(){
    for(Produit produit : produits){
        produit.afficherDetails(); // on fait appel a une methode deja creee dans la classe produit
    }
}

public int calculerTotal(){
    int total = 0;
    for(Produit produit : produits){
        total = total + produit.getPrix() * produit.getQuantite();
    }
    return total;
}
}