package projet_bibliotheque;
import java.time.LocalDate;

/**
 * Classe représentant un membre inscrit à la bibliothèque.
 */


public class Membre {
	
	private int       id;
    private String    nom;
    private String    prenom;
    private String    email;
    private LocalDate adhesionDate;
    
    /**
     * Constructeur
     */

    public Membre(int id, String nom, String prenom, String email, LocalDate adhesionDate) {
        this.id           = id;
        this.nom          = nom;
        this.prenom       = prenom;
        this.email        = email;
        this.adhesionDate = adhesionDate;
    }
    
    
    // Getters
    public int       getId()          { return id; }
    public String    getNom()         { return nom; }
    public String    getPrenom()      { return prenom; }
    public String    getEmail()       { return email; }
    public LocalDate getAdhesionDate(){ return adhesionDate; }
    
    
    // Setters
    public void setNom(String nom)             { this.nom = nom; }
    public void setPrenom(String prenom)       { this.prenom = prenom; }
    public void setEmail(String email)         { this.email = email; }
    public void setAdhesionDate(LocalDate adhesionDate) { this.adhesionDate = adhesionDate; }
    
    
    /**
     * Affiche les détails du membre dans le terminal.
     */
    public void afficherDetails() {
        System.out.println("ID: "             + id);
        System.out.println("Nom: "            + nom);
        System.out.println("Prénom: "         + prenom);
        System.out.println("Email: "          + email);
        System.out.println("Date adhésion: "  + adhesionDate);
    }

}
