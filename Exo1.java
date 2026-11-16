/* TP0 Exercice 1 -- Novembre 2026 */

package exo1;

/* @author zineb */

import java.util.Scanner;

public class Exo1 {

    public static void main(String[] args) {    
        // 6. 
        System.out.println("Au revoir");
        // 7.
        String prenom;
        Scanner sc;
        sc = new Scanner(System.in);
        System.out.println("Bonjour, quel est votre prenom ?");
        prenom = sc.nextLine();
        System.err.println("Votre prénom est: " + prenom);
    }
    
}
