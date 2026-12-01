package model.circuit;

import model.Complex;
import model.components.*;
import model.source.*;

public abstract class Circuit {

    private static final int MAX_COMPONENT = 5;

    protected Component[] components = new Component[MAX_COMPONENT];
    protected int componentCount = 0;
    protected Component[] errorComponents = new Component[MAX_COMPONENT];
    protected int errorComponentCount = 0;

    protected int totalComponentCount = 0;

    protected int capacitor_num = 0;
    protected int inductor_num = 0;
    protected int resistor_num = 0;
    protected boolean overload = false;

    protected ComponentData[] data = new ComponentData[MAX_COMPONENT];

    protected Source source;
    protected boolean isShort = false;

    public Circuit(double voltage){
        this.source = new SourceDC(voltage);
    }

    public Circuit(double voltage, double frequency){
        this.source = new SourceAC(voltage, frequency);
    }

    //used to transfer data when change circuit type
    public Circuit(Circuit other) {
        this.source = other.source;
        this.componentCount = other.componentCount;
        this.totalComponentCount = other.totalComponentCount;
        this.errorComponentCount = other.errorComponentCount;
        this.capacitor_num = other.capacitor_num;
        this.inductor_num = other.inductor_num;
        this.resistor_num = other.resistor_num;
        this.overload = other.overload;
        this.isShort = other.isShort;
        for (int i = 0; i < this.componentCount; i++) {
            this.components[i] = other.components[i];
            this.data[i] = other.data[i];
        }
        for (int i = 0; i < this.errorComponentCount; i++) {
            this.errorComponents[i] = other.errorComponents[i];
        }
    }

    public void setSource(Source source) {
        this.source = source;
    }

    public Source getSource(){
        return source;
    }

    public boolean canAddComponent(){
        if(componentCount >= MAX_COMPONENT){
            return false;
        }
        return true;
    }

    public Component addCapacitor(double c){
        if (canAddComponent()) {
            Capacitor k = new Capacitor(c);
            k.setName("C"+Integer.toString(totalComponentCount+1));

            if(data[componentCount] == null) {
                data[componentCount] = new ComponentData(k.getName());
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

            return k;
        }
        return null;
    }

    public Component addInductor(double l) {
        if (canAddComponent()) {
            Inductor k = new Inductor(l);
            k.setName("L"+Integer.toString(totalComponentCount+1));
            if(data[componentCount] == null) {
                data[componentCount] = new ComponentData(k.getName());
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
            return k;
        }
        return null;
    }

    public Component addResistor(double r) {
        if (canAddComponent()) {
            Resistor k =  new Resistor(r);
            k.setName("R"+Integer.toString(totalComponentCount+1));
            if(data[componentCount] == null) {
                data[componentCount] = new ComponentData(k.getName());
            }
            this.components[componentCount] = k;
            data[componentCount].setR(new Complex(k.getResistance(), 0.0));
            resistor_num++;
            componentCount++;
            totalComponentCount++;
            return k;
        }
        return null;
    }

    public boolean deleteComponent(String name) {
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
                return true;
            }
        }
        return false;
    }

    public boolean updateComponentValue(String name,double newValue){
        for(int i = 0;i<this.componentCount;i++){
            if(this.components[i].getName().equals(name)){
                Component k = this.components[i];
                if(k instanceof Capacitor){
                    ((Capacitor) k).setCapacitance(newValue);
                }
                else if(k instanceof Resistor){
                    ((Resistor) k).setResistance(newValue);
                }
                else if(k instanceof Inductor){
                    ((Inductor) k).setInductance(newValue);
                }
                return true;
            }
        }
        return false;
    }

    public void clearComponent(){
        for(int i = 0;i<this.componentCount;i++){
            components[i] = null;
            errorComponents[i] = null;
            data[i] = null;
        }
        overload = false;
        isShort = false;
        errorComponentCount = 0;
        componentCount=0;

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

    protected String[] convert(Component[] component, int count){
        String[] componentNames =  new String[count];
        for(int i=0; i < count; i++){
            componentNames[i] = component[i].getName();
        }
        return componentNames;
    }

    protected String[] convert(ComponentData[] data, int count, char type){
        String[] value = new String[count];
        switch (type){
            case 'I':
                for(int i=0; i < count; i++){
                    value[i] = data[i].getI().toString();
                }
                return value;
            case 'U':
                for(int i=0; i < count; i++){
                    value[i] = data[i].getU().toString();
                }
                return value;
            case 'R':
                for(int i=0; i < count; i++){
                    value[i] = data[i].getR().toString();
                }
                return value;
            default:
                return null;
        }
    }

    public abstract CalculationResult calculate();
}
