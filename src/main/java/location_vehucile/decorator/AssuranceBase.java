
package location_vehucile.decorator;

public class AssuranceBase implements Assurance {

    private final double prixBase;

    public AssuranceBase(double prixBase) {
        if (prixBase < 0) {
            throw new IllegalArgumentException("Prix invalide");
        }
        this.prixBase = prixBase;
    }

    @Override
    public double calculerPrix() {
        return prixBase;
    }

    @Override
    public String getDescription() {
        return "Location sans assurance supplementaire";
    }
}
