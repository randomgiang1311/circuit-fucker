package model.components;

public class Capacitor extends Component {

    private double capacitance;

    public Capacitor(double capacitance) {
        if(capacitance <= 0){
            throw new IllegalArgumentException("Capacitance cannot be negative");
        }
        this.capacitance = capacitance;
    }

    public double getCapacitance() {
        return capacitance;
    }

    public void setCapacitance(double capacitance) {
        if(capacitance <= 0){
            throw new IllegalArgumentException("Capacitance cannot be negative");
        }
        this.capacitance = capacitance;
    }

}
