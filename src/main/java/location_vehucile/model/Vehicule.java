
package location_vehucile.model;

public class Vehicule {

    private String immatriculation;
    private String modele;
    private Gamme gamme;
    private boolean disponible;

    public Vehicule(String immatriculation, String modele, Gamme gamme) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.gamme = gamme;
        this.disponible = true;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getModele() {
        return modele;
    }

    public Gamme getGamme() {
        return gamme;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return modele + " (" + immatriculation + ") - " + gamme;
    }
}
