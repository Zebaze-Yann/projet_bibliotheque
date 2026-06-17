package projet_bibliotheque;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 * Classe DAO pour gérer les opérations sur la table livres.
 */

public class LivreDAO {

	
	/**
     * Ajoute un livre dans la base de données.
     */
	
	public void ajouter(Livre livre) {
		String sql="INSERT INTO livres (titre,auteur,categorie,nombre_exemplaires) VALUES(?,?,?,?)";
		// les points d'interrogation ici sont l'équivalent des placeholders(espace vides)
		try (Connection conn=DBConnection.getConnection();
			 PreparedStatement stmt=conn.prepareStatement(sql)	){
			//scanner va attribuer des index à chacun des ? commençant par 1
			stmt.setString(1, livre.getTitre());
			stmt.setString(2, livre.getAuteur());
			stmt.setString(3, livre.getCategorie());
			stmt.setInt(4, livre.getNombreExemplaires());
			
			stmt.executeUpdate();
			System.out.println("livre ajouté avec succès");
			
		}catch(SQLException e) {
			System.out.println("erreur lors de l'ajout du livre:"+ e.getMessage());
		}
	}
			
		/**
	     * Retourne tous les livres de la base de données.
	     */
		
		public List<Livre> getTousLesLivres(){
			List<Livre> livres=new ArrayList<>();
			String sql= "SELECT * FROM livres";
			
			try(Connection conn= DBConnection.getConnection();
					PreparedStatement stmt =conn.prepareStatement(sql);
					ResultSet rs=stmt.executeQuery()){
				
				while(rs.next()) {
					
					Livre livre=new Livre(
							rs.getInt("id"),
							rs.getString("titre"),
							rs.getString("auteur"),
							rs.getString("categorie"),
							rs.getInt("nombre_exemplaires"));
					
					livres.add(livre);
				}
				}catch(SQLException e) {
					System.out.println("erreur lors de la récupération des livres:"+e.getMessage());
				}
				return livres;
			}
			
			 /**
		     * Recherche des livres par titre.
		     */
			public List<Livre> rechercheParTitre(String titre){
				List<Livre> livres=new ArrayList<>();
				String sql="SELECT * FROM livres WHERE titre ILIKE ?";
						
				try(Connection conn=DBConnection.getConnection();
						PreparedStatement stmt=conn.prepareStatement(sql)){
					
					stmt.setString(1,"%"+ titre + "%");
					ResultSet rs=stmt.executeQuery();
					while(rs.next()) {
						Livre livre=new Livre(
								rs.getInt("id"),
								rs.getString("titre"),
								rs.getString("auteur"),
								rs.getString("categorie"),
								rs.getInt("nombre_exemplaires")
								);
						
						
						livres.add(livre);
					}
				}catch(SQLException e) {
						
						System.out.println("erreur lors de la recherche:"+ e.getMessage());
					}
					return livres;
					
				}
			
			public List<Livre> afficherParAuteur(String auteur){

				List <Livre> livres=new ArrayList<>();
				String sql="SELECT * FROM livres WHERE auteur ILIKE ?";

				try(Connection conn=DBConnection.getConnection();
				    PreparedStatement stmt=conn.prepareStatement(sql)){
				    stmt.setString(1,"%"+auteur+"%");
				    ResultSet rs=stmt.executeQuery();
				    
				    while(rs.next()){
				    Livre livre=new Livre(
				    rs.getInt("id"),
				    rs.getString("titre"),
				    rs.getString("auteur"),
				    rs.getString("categorie"),
				    rs.getInt("nombre_exemplaires"));
				    
				    livres.add(livre);}
				    }catch(SQLException e){
				    
				    System.out.println("erreur lors de la recherche:"+e.getMessage());}
				    return livres;
				    }
				    


				public List<Livre> afficherParCategorie(String categorie){

				List <Livre> livres=new ArrayList<>();
				String sql="SELECT * FROM livres WHERE categorie ILIKE ?";

				try(Connection conn=DBConnection.getConnection();
				    PreparedStatement stmt=conn.prepareStatement(sql)){
				    stmt.setString(1,"%"+categorie+"%");
				    ResultSet rs=stmt.executeQuery();
				    
				    while(rs.next()){
				    Livre livre=new Livre(
				    rs.getInt("id"),
				    rs.getString("titre"),
				    rs.getString("auteur"),
				    rs.getString("categorie"),
				    rs.getInt("nombre_exemplaires"));
				    
				    livres.add(livre);}
				    }catch(SQLException e){
				    
				    System.out.println("erreur lors de la recherche:"+e.getMessage());}
				    return livres;
				    }




				public void updateLivre(Livre livre){

				String sql="UPDATE livres SET titre=? , auteur=?, categorie=?, nombre_exemplaires=? WHERE id=?";

				try(Connection conn=DBConnection.getConnection();
				    PreparedStatement stmt=conn.prepareStatement(sql)){
				    stmt.setString(1,livre.getTitre());
				    stmt.setString(2,livre.getAuteur());
				    stmt.setString(3,livre.getCategorie());
				    stmt.setInt(4,livre.getNombreExemplaires());
				    stmt.setInt(5,livre.getId());
				    stmt.executeUpdate();
				    System.out.println("livre modifiée");
				   
				    }catch(SQLException e){
				    
				    System.out.println("erreur lors de la modification:"+e.getMessage());}
				  
				    }




				public void supprimer(Livre livre){

				String sql="DELETE FROM livres where id=?";

				try(Connection conn=DBConnection.getConnection();
				    PreparedStatement stmt=conn.prepareStatement(sql)){
				    stmt.setInt(1,livre.getId());

				stmt.executeUpdate();
				System.out.println("livre supprimé");
				}catch(SQLException e){
				System.out.println("erreur lors de la suppression:"+e.getMessage());
				}
				}



				
			
			
			
			
			
		
	}

