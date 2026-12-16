package gestionMagasin;

/**
 *
 * @author zineb mrani BDML3
 */
public class Client {

    private int id;
    private String nom;
    private String email;

public Client(int id, String nom, String email){
    this.id = id;
    this.nom = nom;
    this.email = email;
}

public int getId(){return id;}

public String getNom(){return nom;}

public String getEmail(){return email;}

public void setId(int i){id = i;}

public void setNom(String n){nom = n;}

public void setEmail(String e){email = e;}

public void afficherDetails(){
    System.out.println("Id : " + id);
    System.out.println("Nom : " + nom);
    System.out.println("Email : " + email);
}
}