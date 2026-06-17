package projet_bibliotheque;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;


public class MembreDAO {
	
	
	public void ajouter(Membre membre) {
		String sql="INSERT INTO membres(nom,prenom,email,adhesion_date) VALUES(?,?,?,?)";
		try(Connection conn=DBConnection.getConnection();
			PreparedStatement stmt=conn.prepareStatement(sql)){
			stmt.setString(1,membre.getNom());
			stmt.setString(2,membre.getPrenom());
			stmt.setString(3,membre.getEmail());
			stmt.setDate(4,Date.valueOf(membre.getAdhesionDate()));//conversion LocalDate en sql.Date
			stmt.executeUpdate();
			System.out.println("membre ajouté avec succès");
			
		}catch(SQLException e) {
		System.out.println("erreur lors de l'insertion des données:"+e.getMessage());
	}

}
	
	
	public List<Membre> getTousLesMembres(){
		List <Membre> membres=new ArrayList<>();
		String sql="SELECT * FROM membres";
		try(Connection conn=DBConnection.getConnection();
			PreparedStatement stmt=conn.prepareStatement(sql);
				ResultSet rs=stmt.executeQuery()){
			
			while(rs.next()) {
				Membre membre=new Membre(
				rs.getInt("id"),
				rs.getString("nom"),
				rs.getString("prenom"),
				rs.getString("email"),
				rs.getDate("adhesion_date").toLocalDate());
				membres.add(membre);
			}
			
		}catch(SQLException e) {
			System.out.println("erreur lors de l'accès aux données:"+e.getMessage());
		}
		return membres;
		
	}
	
	public Membre rechercheParNom(String nom) {
		Membre membre=null;
		String sql="SELECT * FROM membres WHERE nom ILIKE ?";
		try(Connection conn=DBConnection.getConnection();
			PreparedStatement stmt=conn.prepareStatement(sql)){
			stmt.setString(1,"%"+nom+"%");
			
			ResultSet rs=stmt.executeQuery();
			if(rs.next()) {
			 membre=new Membre(
					rs.getInt("id"),
					rs.getString("nom"),
					rs.getString("prenom"),
					rs.getString("email"),
					rs.getDate("adhesion_date").toLocalDate()//conversion sql.Date en localDate
					);
			}
					
		}catch(SQLException e) {
			System.out.println("erreur lors de la recherche:"+e.getMessage());
		}
		
		return membre;
		
	}
	
	public void supprimer(Membre membre) {
		String sql="DELETE FROM membres WHERE id=?";
		try(Connection conn=DBConnection.getConnection();
			PreparedStatement stmt=conn.prepareStatement(sql)){
			
			stmt.setInt(1, membre.getId());
			stmt.executeUpdate();
			
		System.out.println("membre supprimé");
		}catch(SQLException e) {
			System.out.println("erreur lors de la suppression:"+ e.getMessage());
		}
		
	}
	
	
	
	
	
}