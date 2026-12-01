package model.circuit;

import model.components.*;
import model.source.*;
import model.Complex;

public class ParallelCircuit extends Circuit implements CalculateVolt, CalculateElectricCurrent, CalculateEquResistance {

    public ParallelCircuit(double voltage) {
        super(voltage);
    }
    public ParallelCircuit(double voltage,double frequency) {
        super(voltage,frequency);
    }

    public ParallelCircuit(Circuit other){
        super(other);
    }

    @Override
    public void Volt() {
        double volt = this.source.getVoltage();
        for (int i=0;i<this.componentCount;i++) {
            this.data[i].setU(new Complex(volt,0));
        }
    }

    @Override
    public Complex EquResistance() {
        Complex sum = new Complex(0,0);
        Complex temp, one = new Complex(1,0);
        for (int i=0;i<this.componentCount;i++) {
            temp = this.data[i].getR();
            temp = one.divideComplex(temp);
            if (Double.isNaN(temp.real)) {
                continue;
            }
            sum = sum.addComplex(temp);
        }
        return one.divideComplex(sum);
    }

    @Override
    public void CalElectricCurrent() {
        Complex volt = new Complex(this.source.getVoltage(),0);
        Complex temp;
        for (int i=0;i<this.componentCount;i++) {
            temp = this.data[i].getR();
            if (temp.real == 0 && temp.img == 0) {
                this.isShort = true;
                this.errorComponents[this.errorComponentCount] = this.components[i];
                this.errorComponentCount++;
            }

            if ((this.source) instanceof SourceDC && this.components[i] instanceof Capacitor) {
                this.data[i].setI(new Complex(0,0));
                continue;
            }
            temp = volt.divideComplex(temp);
            this.data[i].setI(temp);
        }
    }

    @Override
    public CalculationResult calculate() {

        if(this.componentCount == 0) return null;

        this.Volt();
        Complex equResistance = this.EquResistance();
        String equResistanceString = equResistance.toString();
        this.CalElectricCurrent();

        String[] valueI = convert(data, componentCount, 'I');
        String[] valueU = convert(data, componentCount, 'U');
        String[] valueR = convert(data, componentCount, 'R');

        String[] componentNames = convert(components, componentCount);
        String[] errorComponentNames = convert(errorComponents, errorComponentCount);

        CalculationResult result = new CalculationResult(
                isShort,
                errorComponentCount,
                componentCount,
                errorComponentNames,
                componentNames,
                valueU,
                valueI,
                valueR,
                equResistanceString
        );

        return result;
    }

    @Override
    public void display(){
        super.display();
        if(!this.isShort){
            System.out.println(this.EquResistance());
        }

    }

}
