package location_vehucile.model;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Location {

    private Client client;
    private Vehicule vehicule;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    public Location(Client client, Vehicule vehicule,
                    LocalDate dateDebut, LocalDate dateFin) {
        if (client == null || vehicule == null ||
                dateDebut == null || dateFin == null) {
            throw new IllegalArgumentException("Informations obligatoires.");
        }

        if (dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("Dates invalides.");
        }

        this.client = client;
        this.vehicule = vehicule;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    public Client getClient() {
        return client;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public long getNombreJours() {
        return ChronoUnit.DAYS.between(dateDebut, dateFin);
    }
}

