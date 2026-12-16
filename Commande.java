package gestionMagasin;

import java.util.ArrayList;

/**
 *
 * @author zineb mrani BDML3
 */
public class Commande {

    private int idCommande;
    private Client client;
    private ArrayList<Produit> produitsCommandes;
    private int total;

public Commande(int idCommande, Client client, Panier panier){
    this.idCommande = idCommande;
    this.client = client;
    this.produitsCommandes = new ArrayList<Produit>(panier.getProduits());
    this.total = panier.calculerTotal();
}

public void afficherDetailsCommande(){
    System.out.println("Id commande : " + idCommande);
    System.out.println("Client : ");
    client.afficherDetails();
    System.out.println("Produits commandes : ");
    for(Produit produit : produitsCommandes){
        produit.afficherDetails();
    }
    System.out.println("Total : " + total);
}
}