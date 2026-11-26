package components;

public class Inductor extends Component {
	private double inductance;
	
	public Inductor(double inductance) {
		this.inductance = inductance;
	}

	public double getInductance() {
		return inductance;
	}

	public void setInductance(double inductance) {
		this.inductance = inductance;
	}

	
}
