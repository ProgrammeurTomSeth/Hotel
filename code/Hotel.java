public class Hotel {
    String nom;
    String emplacement;
    String pays;

    public Hotel(String nom, String emplacement, String pays) {
        this.nom = nom;
        this.emplacement = emplacement;
        this.pays = pays;
    }
    public String getNom() {
        return nom;
    }
    public String getEmplacement() {
        return emplacement;
    }
    public String getPays() {
        return pays;
    }
}