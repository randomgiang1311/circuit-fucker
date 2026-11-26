package frontend;
import circuit.*;
import complex_num.*;
import components.*;
import source.*;


public class Main {

	public static void main(String[] args) {
		Circuit x = new ParallelCircuit(12);
		x.addResistor(100);
		x.addCapacitor(0.0001);
		x.addCapacitor(0.0001);
		x.Calculate();
		x.show();
	}

}
