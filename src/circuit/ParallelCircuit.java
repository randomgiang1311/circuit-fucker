package circuit;
import components.*;
import source.*;
import complex_num.*;

public class ParallelCircuit extends Circuit implements CalculateCurrInt, CalculateEquResistance, CalculateVolt {
	public ParallelCircuit(double voltage) {
		super(voltage);
	}
	public ParallelCircuit(double voltage,double frequency) {
		super(voltage,frequency);
	}
	
	@Override
	
	public void Volt() {
		double volt = this.source.getVoltage();
		for (int i=0;i<this.ComponentCount;i++) {
			this.components[i].setVoltage(new Complex(volt,0));
		}
	}
	
	public Complex EquResistance() {
		Complex sum = new Complex(0,0);
		Complex temp, one = new Complex(1,0);
		for (int i=0;i<this.ComponentCount;i++) {
			temp = this.components[i].getResistance();
			temp = one.divideComplex(temp);
			if (Double.isNaN(temp.real)) {
				continue;
			}
			sum = sum.addComplex(temp);
		}
		return one.divideComplex(sum);
	}
	
	public void CurrInt() {
		Complex volt = new Complex(this.source.getVoltage(),0);
		Complex temp;
		for (int i=0;i<this.ComponentCount;i++) {
			temp = this.components[i].getResistance();
			if (temp.real == 0 && temp.img == 0) {
				this.toggle = true;
				this.ErrorComponents[this.EComponentCount] = this.components[i];
				this.EComponentCount++;	
			}
			
			if ((this.source) instanceof SourceDC && this.components[i] instanceof Capacitor) {
				this.components[i].setCurr_intensity(new Complex(0,0));
				continue;
			}
			temp = volt.divideComplex(temp);
			this.components[i].setCurr_intensity(temp);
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
