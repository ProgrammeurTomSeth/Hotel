public class Application {
    public static void main(String[] args) {
        Client client1 = new Client("Alice Dupont", "alice@mail.com");
        Client client2 = new Client("Bob Martin", "bob@mail.com");
        Chambre chambre1 = new Chambre(101, "simple");
        Chambre chambre2 = new Chambre(102, "double");
        Chambre chambre3 = new Chambre(103, "suite");
        Hotel hotel = new Hotel("L'hotel du Père Noël","Avenue des Rennes","Laponie");
        hotel.ajouterChambre(chambre1);
        hotel.ajouterChambre(chambre2);
        hotel.ajouterChambre(chambre3);
        hotel.afficherChambresDisponibles();
        String dateDebut = "2024-12-21";
        String dateFin = "2024-12-28";
        hotel.reserverChambre(client1, chambre1, dateDebut, dateFin);
        hotel.afficherReservations();
        hotel.reserverChambre(client2, chambre1, dateDebut, dateFin);
        hotel.afficherChambresDisponibles();
        hotel.changerAffectation(client1,chambre1,chambre2);
        hotel.reserverChambre(client2, chambre1, dateDebut, dateFin);
        hotel.afficherReservations();
        hotel.afficherChambresDisponibles();
        hotel.supressionReservation(client1,chambre2);
        hotel.afficherReservations();
        hotel.afficherChambresDisponibles();
    }}