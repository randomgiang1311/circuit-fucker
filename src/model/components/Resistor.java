package model.components;
import model.Complex;

public class Resistor extends Component {

    private double resistance;

    public Resistor(double resistance){
        if (resistance < 0) {
            throw new IllegalArgumentException("Resistance cannot be negative");
        }
        this.resistance = resistance;
    }

    public double getResistance(){
        return resistance;
    }

    public void setResistance(double resistance){
        if (resistance < 0){
            throw new IllegalArgumentException("Resistance cannot be negative");
        }
        this.resistance = resistance;
    }


}
