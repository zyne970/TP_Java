package tp1;

/*@author zineb*/

public class Personne {

    private String nom;
    private String prenom;
    private int anNaissance;
    
    public Personne(String nom, String prenom, int anNaissance){
        this.nom = nom;
        this.prenom = prenom;
        this.anNaissance = anNaissance;
    }
    
    public Personne(String prenom, int anNaissance){
        this.nom = "inconnu";
        this.prenom = prenom;
        this.anNaissance = anNaissance;
    }
    
    
    public Personne(){
        this.nom = "Potter";
        this.prenom = "Harry";
        this.anNaissance = 1980;
                
    }
   
    public String getNom(){return nom;}
    
    public String getPrenom(){return prenom;}
    
    public int getanNaissance(){return anNaissance;}
    
    public void setNom (String n){nom = n;}
    
    public void setPrenom (String p){prenom = p;}
    
    public void setanNaissance (int an){anNaissance = an;}
    
    public int calculerAge(){
        return 2026 - anNaissance;
    }
    
    public void afficherInfos(){
        System.out.println("Nom : " + nom);
        System.out.println("Prenom : " + prenom);
        System.out.println("Année de naissance : " + anNaissance);
    }
   
    public static void main(String[] args) {

    }
    
}
