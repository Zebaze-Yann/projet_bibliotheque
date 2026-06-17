package projet_bibliotheque;
import java.util.Scanner;
import java.util.List;
/**
 * point d'entrée de l'application.
 * Affiche le menu interactif et relie toutes les classes ensemble.
 */

public class Main {
	
	static Scanner scanner=new Scanner(System.in);
	static LivreDAO livreDAO=new LivreDAO();
	static MembreDAO membreDAO=new MembreDAO();
	static EmpruntDAO empruntDAO = new EmpruntDAO();
	public static void main(String[] args) {
	
		int choix;
		
		do {
			System.out.println("\n==========================");
			System.out.println("MENU PRINCIPAL");
			System.out.println("===========================");
			System.out.println("1. Gestion des Livres");
			System.out.println("2. Gestion des Membres");
			System.out.println("3. Gestion des Emprunts");
			System.out.println("0. Quitter");
			
			choix =lireEntier("Votre choix:");
			
			switch(choix){
				
				case 1: menuLivres(); break;
				case 2: menuMembres(); break;
				case 3: menuEmprunts(); break;
				case 0: System.out.println("voulez-vous vraiment quitter?(o/n):");
				String confirm = scanner.nextLine();
				if(confirm.equalsIgnoreCase("o")) {
					System.out.println("Au revoir!");
				}else {
					choix=-1; //on remet une valeur !=0 pour rester dans la boucle
				}
				break;
				default: System.out.println("choix non valide");
			}
		}while(choix!=0);
		
	}
	static void menuLivres() {
		int choix;
		do {
		System.out.println("\n----------Gestion des Livre----------");
		System.out.println("1. Afficher tous les livres");
		System.out.println("2. Ajouter un livre");
		System.out.println("3. Rechercher un livre");
		System.out.println("4. Modifier un livre");
		System.out.println("5. Supprimer un livre");
		System.out.println("0.retour au menu principal");
		
		choix =lireEntier("votre choix:");
		
		switch(choix){
			case 1: afficherTousLesLivres(); break;
			case 2: ajouterLivre(); break;
			case 3: rechercherLivre(); break;
			case 4:	modifierLivre(); break;
			case 5: supprimerLivre(); break;
			case 0:	break;
			default:System.out.println("choix invalide");
		}
			
		}while(choix!=0);
	}
	
	static void afficherTousLesLivres() {
		List<Livre> livres=livreDAO.getTousLesLivres();
		
		if(livres.isEmpty()) {
			System.out.println("Aucun livre dans la bibliotheque");
		}else {
			System.out.println("\n------liste des livres------");
			for(Livre livre:livres) {
				livre.afficherDetails();
				System.out.println("---");
			}
		}
	}
	
	
	static void ajouterLivre() {
		System.out.println("\n--- Ajouter un livre ---");
		System.out.println("Titre:");
		String titre=scanner.nextLine();
		
		System.out.println("Auteur:");
		String auteur=scanner.nextLine();
		
		System.out.println("categorie:");
		String categorie=scanner.nextLine();
		
		int nombreExemplaires=lireEntier("Nombre d'exemplaires:");
		
		 // On crée l'objet Livre avec id=0 car la BD génère l'id automatiquement
		
		Livre livre=new Livre(0,titre,auteur,categorie,nombreExemplaires);
		livreDAO.ajouter(livre);
		
		}
	
	
	
	static void rechercherLivre() {
		System.out.println("\n---- Rechercher un livre-----");
		System.out.println("1. Par titre");
		System.out.println("2. Par auteur");
		System.out.println("3. Par catégorie");
		int choix=lireEntier("votre choix:");

		
		System.out.print("votre recherche:");
		String recherche=scanner.nextLine();
		List<Livre> livres;
		
		switch(choix) {
		case 1: livres=livreDAO.rechercheParTitre(recherche); break;
		case 2: livres=livreDAO.afficherParAuteur(recherche); break;
		case 3: livres=livreDAO.afficherParCategorie(recherche); break;
		default:
			System.out.println("choix invalide");
			return;
		}
		if(livres.isEmpty()) {
		System.out.println("aucun livre trouvé");	
		}else {
			for(Livre livre:livres) {
				livre.afficherDetails();
				System.out.println("----");
			}
		}
;	}
	
	
	static void modifierLivre() {
		
		System.out.println("\n-----Modifier un livre");
		
		// D'abord on affiche tous les livres pour que l'utilisateur voie les IDs
		
		afficherTousLesLivres();
		
		int id=lireEntier("Entrer l'ID du livre à modifier");
		
		System.out.print("Nouveau titre:");
		String titre=scanner.nextLine();
		
		System.out.print("Nouvel auteur:");
		String auteur=scanner.nextLine();
		
		System.out.print("Nouvelle catégorie:");
		String categorie=scanner.nextLine();
		
		int nombreExemplaires=lireEntier("Nouveau nombre d'exemplaires:");
		
		Livre livre=new Livre(id,titre,auteur,categorie,nombreExemplaires);
		livreDAO.updateLivre(livre);
	}
	
	static void supprimerLivre() {
		System.out.println("\n-----Supprimer un livre----");
		
		// On affiche tous les livres pour que l'utilisateur voie les IDs
		
		afficherTousLesLivres();
		int id=lireEntier("entrez l'ID du livre à supprimer:");
		Livre livre=new Livre(id,"","","",0);
		livreDAO.supprimer(livre);
	}
	
	
	
	
	static void menuMembres() {
		
		int choix;
		
		do {
			System.out.println("\n----Gestion des Membres------");
			System.out.println("1. Afficher tous les membres");
			System.out.println("2. Inscrire un membre");
			System.out.println("3. rechercher un membre");
			System.out.println("4. supprimer un membre");
			System.out.println("0. Retour au menu principal");
			
			choix=lireEntier("Votre choix:");
			
			switch(choix) {
			case 1: afficherTousLesMembres(); break;
			case 2: ajouterMembre(); break;
			case 3: rechercherMembre(); break;
			case 4: supprimerMembre(); break;
			case 0: break;
			default:System.out.println("choix non valide");
			}
		}while(choix!=0);
		
		
			
	}
	
	static void afficherTousLesMembres() {
		List<Membre> membres=membreDAO.getTousLesMembres();
		
		if(membres.isEmpty()) {
			System.out.println("Aucun membre inscrit");
				
		}else {
			System.out.println("\n----liste des membres-------");
			for(Membre membre:membres) {
				membre.afficherDetails();
				System.out.println("----");
			}
		}
		
	}
	
	static boolean estNomValide(String nom) {
		return !nom.isBlank() && nom.matches("[a-zA-ZÀ-ÿ\\s\\-']+");
	}
	
	static boolean estEmailValide(String email) {
		return email.matches("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}");
	}
	
	static void ajouterMembre() {
		
		System.out.println("\n---Inscrire un membre----");
		
		 // Saisie et validation du nom
		
		String nom;
		
		while(true) {
			System.out.print("Nom (ou 0 pour annuler):");
			nom=scanner.nextLine();
			if(nom.equals("0")) {
			System.out.println("Opération annulée");
			return;
			}
			
			if(estNomValide(nom)) break;
			System.out.println("Nom invalide. Lettres uniquement");
		}
		
		 // Saisie et validation du prénom
		
		String prenom;
		
		while(true) {
			System.out.print("Prénom (ou 0 pour annuler):");
			prenom=scanner.nextLine();
			if(prenom.equals("0")) {
			System.out.println("Opération annulée");
			return;
			}
			
			if(estNomValide(prenom)) break;
			System.out.println("Prénom invalide. Lettres uniquement");
		}
		
		//Saisie et validation de l'email
		
		String email;
		
		while(true) {
			System.out.print("Email (ou 0 pour annuler):");
			email=scanner.nextLine();
			if(email.equals("0")) {
			System.out.println("Opération annulée");
			return;
			}
			
			if(estEmailValide(email)) break;
			System.out.println("Email invalide. Format attendu: exemple@domaine.com");
		}
		
		//confirmation avant enregistrement
		
		
		System.out.println("\n--- Récapitulatif ---");
		System.out.println("Nom:"+ nom);
		System.out.println("Prenom:"+ prenom);
		System.out.println("Email:"+ email);
		System.out.println("Confirmer l'inscription?(o/n):");
		String confirmation=scanner.nextLine();
		
		if(!confirmation.equalsIgnoreCase("o")) {
			System.out.println("Opération annulée");
			return;
		
		}
		
		
		 // On prend la date d'aujourd'hui automatiquement
		
		Membre membre=new Membre(0,nom,prenom,email,java.time.LocalDate.now());
		membreDAO.ajouter(membre);
	}
	
	
	static void rechercherMembre() {
		System.out.println("\n--- Rechercher un membre ---");
		
		System.out.print("entrez le nom:");
		String nom=scanner.nextLine();
		
		Membre membre=membreDAO.rechercheParNom(nom);
		
		if(membre==null) {
			System.out.println("Aucun membre trouvé");
		}else {
			membre.afficherDetails();
		}
	}
	
	
	static void supprimerMembre() {
		System.out.println("\n---Supprimer un membre---");
		
		// On affiche tous les membres pour que l'utilisateur voie les IDs
		
		afficherTousLesMembres();
		
		int id =lireEntier("Entrer l'ID du membre à supprimer:");
		
		Membre membre=new Membre(id,"","","",null);
		membreDAO.supprimer(membre);
	}

	static void menuEmprunts() {
		
		int choix;
		
		do {
			System.out.println("\n--- Gestion des Emprunts---");
			System.out.println("1. Afficher tous les emprunts");
			System.out.println("2. Enregistrer un emprunt");
			System.out.println("3. Gérer le retour d'un livre");
			System.out.println("4. Afficher les emprunts en retard");
			System.out.println("5. calculer les pénalités d'un emprunt");
			System.out.println("0. Retour au menu principal");
			
			choix=lireEntier("votre choix:");
			
			switch(choix) {
			case 1: afficherTousLesEmprunts(); break;
			case 2: ajouterEmprunt(); break;
			case 3: retourEmprunt(); break;
			case 4: afficherEmpruntsEnRetard(); break;
			case 5: calculerPenalites(); break;
			case 0: break;
			default: System.out.println("choix invalide");
			}
		}while(choix!=0);
	}
	
	
	static void afficherTousLesEmprunts() {
		
		List<Emprunt> emprunts= empruntDAO.afficherTousLesEmprunts();
		
		if(emprunts.isEmpty()){
			System.out.println("aucun emprunt enregistré");
		}else {
			System.out.println("\n---Liste des emprunts----");
			
			for(Emprunt emprunt:emprunts) {
				emprunt.afficherDetails();
				System.out.println("-----");
			}
		}
	}
	
	static void ajouterEmprunt() {
		System.out.println("\n--- Enregistrer un emprunt ---");
		
		// On affiche les membres et les livres pour que l'utilisateur voie les IDs
		
		afficherTousLesMembres();
		afficherTousLesLivres();
		
		int membreId=lireEntier("ID du membre:");
		
		int livreId=lireEntier("ID du livre:");
		
		
		java.time.LocalDate dateRetourPrevue= lireDateFuture("Date de retour prévue(AA-MM-JJ):");
		
		Emprunt emprunt=new Emprunt(0,membreId,livreId,java.time.LocalDate.now(),dateRetourPrevue,null);
		
		empruntDAO.ajouter(emprunt);
	}
	
	
	static void retourEmprunt() {
		System.out.println("\n--- Gérer le retour d'un livre ---");
		
		// On affiche tous les emprunts pour que l'utilisateur voie les IDs
		
		afficherTousLesEmprunts();
		
		int id=lireEntier("ID de l'emprunt");
		
		java.time.LocalDate dateRetourEffective= lireDate("Date de retour effective(AA-MM-JJ):");
		
		Emprunt emprunt = new Emprunt(id,0,0,null,null,dateRetourEffective);
		empruntDAO.retourEmprunt(emprunt);
	}
	
	
	static void afficherEmpruntsEnRetard() {
		List<Emprunt> emprunts= empruntDAO.getEmpruntsEnretard();
		 
		if(emprunts.isEmpty()) {
			System.out.println("Aucun emprunt en retard");
		}else {
			System.out.println("\n--- Emprunts en retard ---");
			for(Emprunt emprunt:emprunts) {
				emprunt.afficherDetails();
				System.out.println("---");
			}
		}
	}
	
	
	static void calculerPenalites() {
	
		System.out.println("\n--- Calculer les pénalités ---");
		
		// On affiche tous les emprunts pour que l'utilisateur voie les IDs
		
		afficherTousLesEmprunts();
	
		int id=lireEntier("ID de l'emprunt:");
		
		List<Emprunt> emprunts = empruntDAO.afficherTousLesEmprunts();
		
		for(Emprunt emprunt:emprunts) {
			if(emprunt.getId()==id) {
				double penalite=emprunt.calculerPenalite();
				if(penalite>0) {
					System.out.println("Pénalité:" + penalite +"F CFA");
				}else {
					System.out.println("aucune pénalité pour cet emprunt");
				}
				
				return;
			}
		}
		System.out.println("Aucun emprunt trouvé avec cet ID");
	}
	
	
	static int lireEntier(String message) {
		
		while(true) {
			System.out.print(message);
			String saisie=scanner.nextLine().trim();
			 try {
				 return Integer.parseInt(saisie);
			 }catch(NumberFormatException e) {
				 System.out.println("valeur invalide. Veuillez entrer un nombre entier");
			 }
		}
	}
	
	
	static java.time.LocalDate lireDate(String message){
		while(true) {
			System.out.print(message);
			String saisie=scanner.nextLine().trim();
			try {
				return java.time.LocalDate.parse(saisie);
				
			}catch(java.time.format.DateTimeParseException e) {
				System.out.println("Date invalide. Format attendu : AA-MM-JJ (ex:2025-12-31)");
				
			}
		}
	}
	
	static java.time.LocalDate lireDateFuture(String message){
		while(true) {
			java.time.LocalDate date=lireDate(message);
				if(date.isAfter(java.time.LocalDate.now())) return date;
				System.out.println("La date doit être dans le futur");
			}
		}
	
	
	
	
}
