package gestionMagasin;

/**
 *
 * @author zineb mrani BDML3
 */
public class Produit {
    
    private int id;
    private String nom;
    private int prix;
    private int quantite; 
    
public Produit(int id, String nom, int prix, int quantite){
    this.id = id;
    this.nom = nom;
    this.prix = prix;
    this.quantite = quantite; 
}

public int getId (){return id;}

public String getNom(){return nom;}

public int getPrix(){return prix;}

public int getQuantite(){return quantite;}

public void setId(int i){id = i;}

public void setNom(String n){nom = n;}

public void setPrix(int p){prix = p;}

public void setQuantite(int q){quantite = q;}

public void afficherDetails(){
    System.out.println("Id : " + id);
    System.out.println("Nom : " + nom);
    System.out.println("Prix : " + prix);
    System.out.println("Quantite : " + quantite);
}
}
