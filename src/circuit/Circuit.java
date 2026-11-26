package circuit;
import source.*;
import components.*;
import complex_num.*;

public abstract class Circuit {
	protected Capacitor[] capacitors = new Capacitor[5];
	protected Inductor[] inductors = new Inductor[5];
	protected Resistor[] resistors = new Resistor[5];
	protected Component[] components = new Component[5];
	protected int ComponentCount = 0;
	protected int capacitor_num = 0;
	protected int inductor_num = 0;
	protected int resistor_num = 0;
	protected Source source;
	
	public Circuit(double voltage) {
		this.source = new SourceDC(voltage);
	}
	
	public Circuit(double voltage,double frequency) {
		this.source = new SourceAC(voltage, frequency);
	}
	
	public void addCapacitor(double c) {
		Capacitor k = new Capacitor(c);
		if (this.source instanceof SourceDC) {
			k.setResistance(new Complex(Double.POSITIVE_INFINITY,0));
		}
		else if (this.source instanceof SourceAC) {
	        double f = ((SourceAC) this.source).getFrequency();
	        double x = 1.0 / (2 * Math.PI * f * c);
	        k.setResistance(new Complex(0, -x));
		}
		this.capacitors[capacitor_num] = k;
		this.components[ComponentCount] = k;
		capacitor_num++;
		ComponentCount++;
	}

	public void addInductor(double l) {
		Inductor k = new Inductor(l);
		if (this.source instanceof SourceDC) {
			k.setResistance(new Complex(0,0));
		}
		else if (this.source instanceof SourceAC) {
	        double f = ((SourceAC) this.source).getFrequency();
	        double x = 2 * Math.PI * f * l;
	        k.setResistance(new Complex(0, x));
		}
		this.inductors[capacitor_num] = k;
		this.components[ComponentCount] = k;
		inductor_num++;
		ComponentCount++;
	}
	
	public void addResistor(double r) {
		this.resistors[resistor_num] = new Resistor(r);
		this.components[ComponentCount] = this.resistors[resistor_num];
		resistor_num++;
		ComponentCount++;
	}
	
	public void show() {
		Component k;
		Complex m;
		for (int i=0;i<this.ComponentCount;i++) {
			k = this.components[i];
			m = k.getVoltage();
			m.prints();
			System.out.print(" V   ");
			m = k.getCurr_intensity();
			m.prints();
			System.out.print(" A   ");
			m = k.getResistance();
			m.prints();
			System.out.print(" Ω   ");
			System.out.println();
		}
	}
	
	public abstract void Calculate();
	

}
