package projet_bibliotheque;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Classe représentant un emprunt de livre par un membre.
 */
public class Emprunt {

    private int       id;
    private int       membreId;
    private int       livreId;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;

    /**
     * Constructeur
     */
    public Emprunt(int id, int membreId, int livreId, LocalDate dateEmprunt,
                   LocalDate dateRetourPrevue, LocalDate dateRetourEffective) {
        this.id                   = id;
        this.membreId             = membreId;
        this.livreId              = livreId;
        this.dateEmprunt          = dateEmprunt;
        this.dateRetourPrevue     = dateRetourPrevue;
        this.dateRetourEffective  = dateRetourEffective;
    }

    // Getters
    public int       getId()                   { return id; }
    public int       getMembreId()             { return membreId; }
    public int       getLivreId()              { return livreId; }
    public LocalDate getDateEmprunt()          { return dateEmprunt; }
    public LocalDate getDateRetourPrevue()     { return dateRetourPrevue; }
    public LocalDate getDateRetourEffective()  { return dateRetourEffective; }

    // Setters
    public void setDateRetourEffective(LocalDate dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
    }

    /**
     * Calcule la pénalité en cas de retard.
     * 100 F CFA par jour de retard.
     */
    public double calculerPenalite() {
        // Si le livre n'a pas encore été retourné, pas de pénalité calculable
        if (dateRetourEffective == null) {
        System.out.println("Le livre n'a pas encore été retourné.");
            return 0;
        }

        // Nombre de jours de retard
        long joursRetard = ChronoUnit.DAYS.between(dateRetourPrevue, dateRetourEffective);

        // S'il n'y a pas de retard, la pénalité est 0
        if (joursRetard <= 0) {
        System.out.println("Pas de retard, aucune pénalité.");
            return 0;
        }
        System.out.println("Retard de " + joursRetard + " jour(s).");
        return joursRetard * 100.0;
    }

    /**
     * Affiche les détails de l'emprunt dans le terminal.
     */
    public void afficherDetails() {
        System.out.println("ID emprunt: "        + id);
        System.out.println("Membre ID: "         + membreId);
        System.out.println("Livre ID: "          + livreId);
        System.out.println("Date emprunt: "      + dateEmprunt);
        System.out.println("Retour prévu: "      + dateRetourPrevue);
        System.out.println("Retour effectif: "   + dateRetourEffective);
        System.out.println("Pénalité: "          + calculerPenalite() + " F CFA");
    }
}
