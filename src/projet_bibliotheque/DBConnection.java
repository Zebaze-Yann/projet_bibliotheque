package projet_bibliotheque;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitaire pour gérer la connexion à PostgreSQL.
 * Elle est utilisée par toutes les autres classes du projet.
 */

public class DBConnection {
	
	 // Les informations de connexion à la base de données
    private static final String URL      = "jdbc:postgresql://localhost:5432/bibliotheque";
    private static final String USER     = "postgres";
    private static final String PASSWORD = "postYanbaze26";  // mot de passe


    
    /**
     * Retourne une connexion active à la base de données.
     */
    
    
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
