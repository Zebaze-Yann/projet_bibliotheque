package projet_bibliotheque;

/**
 * Classe représentant un livre dans la bibliothèque.
 */

public class Livre {
	
	  // Attributs privés (encapsulation)
    private int    id;
    private String titre;
    private String auteur;
    private String categorie;
    private int    nombreExemplaires;
    
    
    /**
     * Constructeur : permet de créer un objet Livre avec tous ses attributs.
     */
    public Livre(int id, String titre, String auteur, String categorie, int nombreExemplaires) {
        this.id                = id;
        this.titre             = titre;
        this.auteur            = auteur;
        this.categorie         = categorie;
        this.nombreExemplaires = nombreExemplaires;
    }
 
    // Getters : permettent de lire les attributs depuis l'extérieur
    public int    getId()               { return id; }
    public String getTitre()            { return titre; }
    public String getAuteur()           { return auteur; }
    public String getCategorie()        { return categorie; }
    public int    getNombreExemplaires(){ return nombreExemplaires; }
    
    // Setters : permettent de modifier les attributs depuis l'extérieur
    public void setTitre(String titre)                       { this.titre = titre; }
    public void setAuteur(String auteur)                     { this.auteur = auteur; }
    public void setCategorie(String categorie)               { this.categorie = categorie; }
    public void setNombreExemplaires(int nombreExemplaires)  { this.nombreExemplaires = nombreExemplaires; }
    
    
    /**
     * Affiche les détails du livre dans le terminal.
     */
    public void afficherDetails() {
        System.out.println("ID: "          + id);
        System.out.println("Titre: "       + titre);
        System.out.println("Auteur: "      + auteur);
        System.out.println("Catégorie: "   + categorie);
        System.out.println("Exemplaires: " + nombreExemplaires);
    }
	

}
