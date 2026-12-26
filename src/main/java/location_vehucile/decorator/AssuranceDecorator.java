
package location_vehucile.decorator;

public abstract class AssuranceDecorator implements Assurance {

    protected final Assurance assurance;

    public AssuranceDecorator(Assurance assurance) {
        if (assurance == null) {
            throw new IllegalArgumentException("Assurance obligatoire");
        }
        this.assurance = assurance;
    }
}

