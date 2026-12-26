
package location_vehucile.decorator;

public class AssuranceVol extends AssuranceDecorator {

    public AssuranceVol(Assurance assurance) {
        super(assurance);
    }

    @Override
    public double calculerPrix() {
        return assurance.calculerPrix() + 25;
    }

    @Override
    public String getDescription() {
        return assurance.getDescription() + " + Assurance Vol";
    }
}
