
package location_vehucile.decorator;

public class BrisDeGlace extends AssuranceDecorator {

    public BrisDeGlace(Assurance assurance) {
        super(assurance);
    }

    @Override
    public double calculerPrix() {
        return assurance.calculerPrix() + 15;
    }

    @Override
    public String getDescription() {
        return assurance.getDescription() + " + Assurance Bris de glace";
    }
}

