package circuit;
import components.*;
import source.*;
import complex_num.*;

public class SerialCircuit extends Circuit implements CalculateCurrInt, CalculateEquResistance, CalculateVolt {
	public SerialCircuit(double voltage) {
		super(voltage);
	}
	public SerialCircuit(double voltage,double frequency) {
		super(voltage,frequency);
	}
	
	@Override
	public void Volt() {
		Complex m,n;
		Component k;
		if ((this.source) instanceof SourceDC && this.capacitor_num != 0) {
			for (int i=0;i<this.ComponentCount;i++) {
				k = this.components[i];
				if (k instanceof Capacitor) {
					U[i] = new Complex(this.source.getVoltage()/capacitor_num,0);
				}
				else {
					U[i] = new Complex(0,0);
				}
			}
		}
		else {
			this.CurrInt();
			for (int i=0;i<this.ComponentCount;i++) {
				m = R[i];
				n = I[i];
				U[i] = (m.multiplyComplex(n));
			}
		}
	}
	
	public Complex EquResistance() {
		Complex sum = new Complex(0,0);
		Complex temp;
		for (int i=0;i<this.ComponentCount;i++) {
			temp = R[i];
			sum = sum.addComplex(temp);
		}
		return sum;
	}
	
	public void CurrInt() {
		Complex volt = new Complex(this.source.getVoltage(),0);
		Complex temp = this.EquResistance();
		if ((this.source) instanceof SourceDC && this.capacitor_num != 0) {
			for (int i=0;i<this.ComponentCount;i++) {
				I[i] = new Complex(0,0);
			}
		}
		else {
			for (int i=0;i<this.ComponentCount;i++) {
				I[i] = volt.divideComplex(temp);
			}
		}
	}
	
	public void fuck() {
		super.fuck();
		if (!this.toggle) {
			this.EquResistance().prints();
			System.out.println();
		}
		else this.toggle = false;
	}
	
	public void Calculate() {
		this.Volt();
		this.EquResistance();
		this.CurrInt();
	}
}
