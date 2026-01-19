package metier;

public class Utilisateur{
	private int ID_utilisateur;
	private String username;
	private String password;
	private String typeUtilisateur;
	public Utilisateur(int iD_utilisateur, String username, String password, String typeUtilisateur) {
		super();
		ID_utilisateur = iD_utilisateur;
		this.username = username;
		this.password = password;
		this.typeUtilisateur = typeUtilisateur;
	}
	public int getID_utilisateur() {
		return ID_utilisateur;
	}
	public void setID_utilisateur(int iD_utilisateur) {
		ID_utilisateur = iD_utilisateur;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getTypeUtilisateur() {
		return typeUtilisateur;
	}
	public void setTypeUtilisateur(String typeUtilisateur) {
		this.typeUtilisateur = typeUtilisateur;
	}
	@Override
	public String toString() {
		return "Utilisateur [ID_utilisateur=" + ID_utilisateur + ", username=" + username + ", password=" + password
				+ ", typeUtilisateur=" + typeUtilisateur + "]";
	}
	
	
	
}
