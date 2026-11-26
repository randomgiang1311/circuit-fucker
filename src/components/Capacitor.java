package components;

public class Capacitor extends Component {
	private double capacitance;
	
	public Capacitor(double capacitance) {
		this.capacitance = capacitance;
	}

	public double getCapacitance() {
		return capacitance;
	}

	public void setCapacitance(double capacitance) {
		this.capacitance = capacitance;
	}
	
}
