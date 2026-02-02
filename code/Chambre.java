public class Chambre {
    private Integer numero;
    private String type;
    private Boolean disponible;

    public Chambre(Integer numero, String type){
        this.numero = numero;
        this.type = type;
    }
    public void Disponibilite(Boolean disponible){
        this.disponible = disponible;
    }
    public Integer getNumero() {
        return numero;
    }
    public String getType() {
        return type;
    }
    public Boolean getDisponible() {
        return disponible;
    }
    public void afficherChambresDisponibles(){
        if (this.disponible == true){
            System.out.println("Le chambre " + this.numero + " est disponible !");
        }
    }
    public void ajouterChambres(){

    }
}