package gestionMagasin;

import java.util.ArrayList;

/**
 *
 * @author zineb mrani BDML3
 */
public class Magasin {

    private ArrayList<Produit> produits;

public Magasin(){
    this.produits = new ArrayList<Produit>();
}

public void ajouterProduit(Produit produit){
    produits.add(produit);
}

public void afficherProduitsDisponibles(){
    for(Produit produit : produits){
        if(produit.getQuantite() > 0){
            produit.afficherDetails();
        }
    }
}

public Produit trouverProduitParNom(String nom){
    for(Produit produit : produits){
        if(produit.getNom().equals(nom)){
            return produit;
        }
    }
    return null;
}
}