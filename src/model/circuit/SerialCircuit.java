package model.circuit;

import model.components.*;
import model.source.*;
import model.Complex;

public class SerialCircuit extends Circuit implements CalculateVolt, CalculateCurrInt, CalculateEquResistance {

    //DC
    public SerialCircuit(double voltage) {
        super(voltage);
    }

    //AC
    public SerialCircuit(double voltage,double frequency) {
        super(voltage,frequency);
    }

    public SerialCircuit(Circuit other){
        super(other);
    }

    @Override
    public void Volt() {
        Complex m,n;
        Component k;
        if ((this.source) instanceof SourceDC && this.capacitor_num != 0) {
            for (int i=0;i<this.componentCount;i++) {
                k = this.components[i];
                if (k instanceof Capacitor) {
                    this.data[i].setU(new Complex(this.source.getVoltage()/capacitor_num,0));
                }
                else {
                    this.data[i].setU(new Complex(0,0));
                }
            }
        }
        else {
            this.CurrInt();
            for (int i=0;i<this.componentCount;i++) {
                m = this.data[i].getR();
                n = this.data[i].getI();
                this.data[i].setU(m.multiplyComplex(n));
            }
        }
    }

    @Override
    public Complex EquResistance() {
        Complex sum = new Complex(0,0);
        Complex temp;
        for (int i=0;i<this.componentCount;i++) {
            temp = this.data[i].getR();
            sum = sum.addComplex(temp);
        }
        return sum;
    }

    @Override
    public void CurrInt() {
        Complex volt = new Complex(this.source.getVoltage(),0);
        Complex temp = this.EquResistance();
        if ((this.source) instanceof SourceDC && this.capacitor_num != 0) {
            for (int i=0;i<this.componentCount;i++) {
                this.data[i].setI(new Complex(0,0));
            }
        }
        else {
            for (int i=0;i<this.componentCount;i++) {
                this.data[i].setI(volt.divideComplex(temp));
            }
        }
    }

    @Override
    public void calculate(){
        this.Volt();
        this.EquResistance();
        this.CurrInt();
    }

    @Override
    public void display(){
        super.display();
        if(!this.isShort){
            System.out.println(this.EquResistance());
        }

    }

}
