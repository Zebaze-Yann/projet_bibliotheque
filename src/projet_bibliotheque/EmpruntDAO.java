package projet_bibliotheque;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.sql.Date;
import java.sql.ResultSet;

public class EmpruntDAO {
	
	public void ajouter(Emprunt emprunt) {
		String sqlVerif="SELECT nombre_exemplaires FROM livres WHERE id = ?";
		
		try(Connection conn=DBConnection.getConnection();
			PreparedStatement stmtVerif=conn.prepareStatement(sqlVerif)){
			stmtVerif.setInt(1, emprunt.getLivreId());
			ResultSet rs=stmtVerif.executeQuery();
			
			if(rs.next()) {
				int exemplaires=rs.getInt("nombre_exemplaires");
				if(exemplaires<=0) {
					System.out.println("Emprunt impossible:aucun exemplaire disponible pour ce livre");
					
					return;
				}
				
			}
		}catch(SQLException e) {
			System.out.println("erreur lors de la vérification d'exemplaires:"+ e.getMessage());
			return;
		}
		
		
		String sqlEmprunt="INSERT INTO emprunts (membre_id,livre_id,date_retour_prevue)"
				+ "VALUES(?,?,?)";
		String sqlUpdate="UPDATE livres SET nombre_exemplaires=nombre_exemplaires - 1 WHERE id=?";
		
		try(Connection conn = DBConnection.getConnection()){
			//On désactive l'auto-commit pour faire les deux opérations ensemble
			
			conn.setAutoCommit(false);
			
			try( PreparedStatement stmtEmprunt=conn.prepareStatement(sqlEmprunt);
				 PreparedStatement stmtUpdate=conn.prepareStatement(sqlUpdate)){
					stmtEmprunt.setInt(1,emprunt.getMembreId());
					stmtEmprunt.setInt(2,emprunt.getLivreId());
					stmtEmprunt.setDate(3,Date.valueOf(emprunt.getDateRetourPrevue()));
					stmtEmprunt.executeUpdate();
				
					//Décrémentation du nombre d'exemplaires
					
					stmtUpdate.setInt(1, emprunt.getLivreId());
					stmtUpdate.executeUpdate();
					
					// On valide les deux opérations ensemble
					conn.commit();
		            System.out.println("emprunt enregistré avec succès");
				}	catch(SQLException e) {
					//si une des opérations échoue, on annule tout
					conn.rollback();
					System.out.println("erreur lors du retour:"+e.getMessage());
				}
		}catch(SQLException e) {
			System.out.println("Erreur de connexion:"+ e.getMessage());
		}
		
	
	}
	
	
	public List<Emprunt> afficherTousLesEmprunts(){
		
		List <Emprunt> emprunts=new ArrayList<>();
		String sql="SELECT * FROM emprunts";
		try(Connection conn=DBConnection.getConnection();
			PreparedStatement stmt=conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery()){
			while(rs.next()) {
			Emprunt emprunt=new Emprunt(
					rs.getInt("id"),
					rs.getInt("membre_id"),
					rs.getInt("livre_id"),
					rs.getDate("date_emprunt").toLocalDate(),
					rs.getDate("date_retour_prevue").toLocalDate(),
					rs.getDate("date_retour_effective")!=null?
				    rs.getDate("date_retour_effective").toLocalDate():null
							);
			        emprunts.add(emprunt);
				
			}
		}catch(SQLException e) {
			System.out.println("erreur lors de la récupération des données:"+e.getMessage());
		}
		return emprunts;
	}
	
	
	public void retourEmprunt(Emprunt emprunt) {
		
		String sqlRetour="UPDATE emprunts SET date_retour_effective=? WHERE id=?";
		String sqlUpdate="UPDATE livres SET nombre_exemplaires=nombre_exemplaires + 1 WHERE id=?";
		
		try(Connection conn=DBConnection.getConnection()){
			conn.setAutoCommit(false);
			
			try(PreparedStatement stmtRetour = conn.prepareStatement(sqlRetour);
				PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate)){
					//Mise à jour de la date de retour
				
					stmtRetour.setDate(1, Date.valueOf(emprunt.getDateRetourEffective()));
					stmtRetour.setInt(2, emprunt.getId());
					stmtRetour.executeUpdate();
					
					//On récupère le livre_id de l'emprunt pour incrémenter
					
					String sqlGetLivre="SELECT livre_id FROM emprunts WHERE id=?";
					try(PreparedStatement stmtGetLivre= conn.prepareStatement(sqlGetLivre)){
						stmtGetLivre.setInt(1, emprunt.getId());
						ResultSet rs=stmtGetLivre.executeQuery();
						if(rs.next()) {
							int livreId=rs.getInt("livre_id");
							stmtUpdate.setInt(1, livreId);
							stmtUpdate.executeUpdate();
						}
					}
					
					conn.commit();
					System.out.println("Retour enregistré avec succès.");
				}catch(SQLException e) {
					conn.rollback();
					System.out.println("erreur lors du retour:"+e.getMessage());
				}
		}catch(SQLException e) {
			System.out.println("Erreur de connexion:"+ e.getMessage());
		}
	}
	
	
	public List<Emprunt> getEmpruntsEnretard() {
		List<Emprunt> emprunts=new ArrayList<>();
		String sql="SELECT * FROM emprunts WHERE (date_retour_prevue<CURRENT_DATE AND date_retour_effective IS NULL) OR "
				+ "( date_retour_prevue<date_retour_effective)";
		try(Connection conn=DBConnection.getConnection();
			PreparedStatement stmt=conn.prepareStatement(sql)){
			ResultSet rs=stmt.executeQuery();
			while(rs.next()) {
				Emprunt emprunt=new Emprunt(
						rs.getInt("id"),
						rs.getInt("membre_id"),
						rs.getInt("livre_id"),
						rs.getDate("date_emprunt").toLocalDate(),
						rs.getDate("date_retour_prevue").toLocalDate(),
						rs.getDate("date_retour_effective")!=null?
						rs.getDate("date_retour_effective").toLocalDate():null);
				        emprunts.add(emprunt);
					}
			
		}catch(SQLException e) {
			System.out.println("erreur lors de la récupération des donées:"+e.getMessage());
		}
		 return emprunts;
		
	}
	
	

}
