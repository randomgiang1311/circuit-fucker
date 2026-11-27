package circuit;
import source.*;
import components.*;
import complex_num.*;

public abstract class Circuit {
	protected Component[] components = new Component[5];
	protected int ComponentCount = 0;
	protected Component[] ErrorComponents = new Component[5];
	protected int EComponentCount = 0;
	
	protected int capacitor_num = 0;
	protected int inductor_num = 0;
	protected int resistor_num = 0;
	protected boolean overload = false;
	
	protected Complex[] U = new Complex[5];
	protected Complex[] I = new Complex[5];
	protected Complex[] R = new Complex[5];
	
	protected Source source;
	protected boolean toggle = false;
	
	public Circuit(double voltage) {
		this.source = new SourceDC(voltage);
	}
	
	public Circuit(double voltage,double frequency) {
		this.source = new SourceAC(voltage, frequency);
	}
	
	
	public void addCapacitor(double c) {
		if (this.ComponentCount >= 5) {
			this.overload = true;
		}
		else {
			Capacitor k = new Capacitor(c);
			k.setName("C"+Integer.toString(capacitor_num+1));
			if (this.source instanceof SourceDC) {
				R[ComponentCount] = new Complex(Double.POSITIVE_INFINITY,0);
			}
			else if (this.source instanceof SourceAC) {
		        double f = ((SourceAC) this.source).getFrequency();
		        double x = 1.0 / (2 * Math.PI * f * c);
		        R[ComponentCount] = (new Complex(0, -x));
			}
			this.components[ComponentCount] = k;
			capacitor_num++;
			ComponentCount++;
		}
	}

	public void addInductor(double l) {
		if (this.ComponentCount >= 5) {
			this.overload = true;
		}
		else {
			Inductor k = new Inductor(l);
			k.setName("L"+Integer.toString(inductor_num+1));
			if (this.source instanceof SourceDC) {
				R[ComponentCount] = new Complex(0,0);
			}
			else if (this.source instanceof SourceAC) {
		        double f = ((SourceAC) this.source).getFrequency();
		        double x = 2 * Math.PI * f * l;
		        R[ComponentCount] = new Complex(0, x);
			}
			this.components[ComponentCount] = k;
			inductor_num++;
			ComponentCount++;
		}
	}
	
	public void addResistor(double r) {
		if (this.ComponentCount >= 5) {
			this.overload = true;
		}
		else {
			Resistor k =  new Resistor(r);
			k.setName("R"+Integer.toString(resistor_num+1));
			this.components[ComponentCount] = k;
			R[ComponentCount] = k.getResistance();
			resistor_num++;
			ComponentCount++;
		}
	}
	
	public void deleteComponent(String name) {
		for (int i=0;i<this.ComponentCount;i++) {
			if (this.components[i].getName().equals(name)) {
				Component k = this.components[i];
				if (k instanceof Capacitor) capacitor_num--;
				if (k instanceof Resistor) resistor_num--;
				if (k instanceof Inductor) inductor_num--;
				for (int j=i+1;j<this.ComponentCount;j++) {
					this.components[j-1] = this.components[j];
					this.U[j-1] = this.U[j];
					this.I[j-1] = this.I[j];
					this.R[j-1] = this.R[j];
				}
				ComponentCount--;
				this.components[ComponentCount] = null;
				this.U[ComponentCount] = null;
				this.I[ComponentCount] = null;
				this.R[ComponentCount] = null;
				break;
			}
		}
	}
	
	public void fuck() {
		if (this.overload) System.out.println("Overloaded");
		if (toggle) {
			System.out.println("Short circuited");
			int n = this.EComponentCount;
			for (int i=0;i<n;i++) {
				String k = this.ErrorComponents[i].getName();
				this.deleteComponent(k);
				this.ErrorComponents[i] = null;
			}
			this.EComponentCount = 0;
		}
		else {
			Complex m;
			for (int i=0;i<this.ComponentCount;i++) {
				m = U[i];
				m.prints();
				System.out.print(" V   ");
				m = I[i];
				m.prints();
				System.out.print(" A   ");
				m = R[i];
				m.prints();
				System.out.print(" Ω   ");
				System.out.println();
			}
		}
	}
	
	public abstract void Calculate();
	

}
