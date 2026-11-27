package components;
import complex_num.*;

public class Resistor extends Component {
	Complex resistance;
	public Resistor(double resistance) {
		this.resistance = new Complex(resistance,0.0);
	}

	public Complex getResistance() {
		return resistance;
	}

	public void setResistance(double resistance) {
		this.resistance = new Complex(resistance,0.0);
	}
}
