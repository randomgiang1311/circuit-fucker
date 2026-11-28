package model.circuit;

import model.Complex;
import model.components.*;
import model.source.*;

public abstract class Circuit {

    protected Component[] components = new Component[5];
    protected int componentCount = 0;
    protected Component[] errorComponents = new Component[5];
    protected int errorComponentCount = 0;

    protected int totalComponentCount = 0;

    protected int capacitor_num = 0;
    protected int inductor_num = 0;
    protected int resistor_num = 0;
    protected boolean overload = false;

    protected ElementData[] data = new ElementData[5];

    protected Source source;
    protected boolean isShort = false;

    public Circuit(double voltage){
        this.source = new SourceDC(voltage);
    }

    public Circuit(double voltage, double frequency){
        this.source = new SourceAC(voltage, frequency);
    }

    public boolean addCapacitor(double c){
        if (this.componentCount >= 5) {
            this.overload = true;
            return false;
        }
        else {
            Capacitor k = new Capacitor(c);
            k.setName("C"+Integer.toString(totalComponentCount+1));
            if(data[componentCount] == null) {
                data[componentCount] = new ElementData(k.getName());
            }
            if (this.source instanceof SourceDC) {
                data[componentCount].setR(new Complex(Double.POSITIVE_INFINITY,0));
            }
            else if (this.source instanceof SourceAC) {
                double f = ((SourceAC) this.source).getFrequency();
                double x = 1.0 / (2 * Math.PI * f * c);
                data[componentCount].setR(new Complex(0, -x));
            }
            this.components[componentCount] = k;
            capacitor_num++;
            componentCount++;
            totalComponentCount++;

            return true;
        }
    }

    public boolean addInductor(double l) {
        if (this.componentCount >= 5) {
            this.overload = true;
            return false;
        }
        else {
            Inductor k = new Inductor(l);
            k.setName("L"+Integer.toString(totalComponentCount+1));
            if(data[componentCount] == null) {
                data[componentCount] = new ElementData(k.getName());
            }
            if (this.source instanceof SourceDC) {
                data[componentCount].setR(new Complex(0,0));
            }
            else if (this.source instanceof SourceAC) {
                double f = ((SourceAC) this.source).getFrequency();
                double x = 2 * Math.PI * f * l;
                data[componentCount].setR(new Complex(0, x));
            }
            this.components[componentCount] = k;
            inductor_num++;
            componentCount++;
            totalComponentCount++;
            return true;
        }
    }

    public boolean addResistor(double r) {
        if (this.componentCount >= 5) {
            this.overload = true;
            return false;
        }
        else {
            Resistor k =  new Resistor(r);
            k.setName("R"+Integer.toString(totalComponentCount+1));
            if(data[componentCount] == null) {
                data[componentCount] = new ElementData(k.getName());
            }
            this.components[componentCount] = k;
            data[componentCount].setR(new Complex(k.getResistance(), 0.0));
            resistor_num++;
            componentCount++;
            totalComponentCount++;
            return true;
        }
    }

    public void deleteComponent(String name) {
        for (int i=0;i<this.componentCount;i++) {
            if (this.components[i].getName().equals(name)) {
                Component k = this.components[i];
                if (k instanceof Capacitor) capacitor_num--;
                if (k instanceof Resistor) resistor_num--;
                if (k instanceof Inductor) inductor_num--;
                for (int j=i+1;j<this.componentCount;j++) {
                    this.components[j-1] = this.components[j];
                    this.data[j-1] = this.data[j];
                }

                componentCount--;
                if(overload){
                    overload = false;
                }
                this.components[componentCount] = null;
                this.data[componentCount] = null;
                break;
            }
        }
    }

    public void display(){
        if (this.overload) System.out.println("Circuit overload");

        if(isShort) {
            System.out.println("Short circuited");
            int n = this.errorComponentCount;
            for (int i=0;i<n;i++) {
                String k = this.errorComponents[i].getName();
                System.out.println("Error component : " + k);
                this.deleteComponent(k);
                this.errorComponents[i] = null;
            }
            this.errorComponentCount = 0;
            isShort = false;
        }
        else{
            Complex m;
            for (int i=0;i<this.componentCount;i++) {
                m = data[i].getU();
                System.out.print(m + " V   ");
                m = data[i].getI();
                System.out.print(m + " A   ");
                m = data[i].getR();
                System.out.print(m + " Ω  ");
                System.out.println();
            }
        }
    }

    public abstract void calculate();
}
