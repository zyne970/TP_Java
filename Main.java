package gestionMagasin;

/**
 *
 * @author zineb mrani BDML3
 */
public class Main {

public static void main(String[] args){

    Client client = new Client(1, "jane", "janedoeb@gmail.com");

    Produit p1 = new Produit(1, "armoire", 500, 5);
    Produit p2 = new Produit(2, "matelas", 130, 10);
    Produit p3 = new Produit(3, "table", 50, 8);

    Magasin magasin = new Magasin();
    magasin.ajouterProduit(p1);
    magasin.ajouterProduit(p2);
    magasin.ajouterProduit(p3);

    System.out.println("=== Produits disponibles ===");
    magasin.afficherProduitsDisponibles();

    Panier panier = new Panier();

    Produit produit = magasin.trouverProduitParNom("table");

    if(produit != null){
        panier.ajouterProduit(new Produit(produit.getId(),
                produit.getNom(), produit.getPrix(), 2));
        produit.setQuantite(produit.getQuantite() - 2);
    }

    panier.ajouterProduit(new Produit(p3.getId(),
            p3.getNom(), p3.getPrix(), 1));
    p3.setQuantite(p3.getQuantite() - 1);

    System.out.println("\n=== Panier du client ===");
    panier.afficherPanier();
    System.out.println("Total : " + panier.calculerTotal());

    System.out.println("\n=== Commande du client ===");
    Commande commande = new Commande(1, client, panier);
    commande.afficherDetailsCommande();

    System.out.println("Commande passee avec succes");
}
}