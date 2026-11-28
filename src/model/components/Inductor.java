package model.components;

public class Inductor extends Component{

    private double inductance;

    public Inductor(double inductance) {
        if (inductance < 0) {
            throw new IllegalArgumentException("Inductance cannot be negative");
        }
        this.inductance = inductance;
    }

    public double getInductance() {
        return inductance;
    }

    public void setInductance(double inductance) {
        if (inductance < 0) {
            throw new IllegalArgumentException("Inductance cannot be negative");
        }
        this.inductance = inductance;
    }


}
