package controller;

import model.circuit.Circuit;
import model.circuit.ParallelCircuit;
import model.circuit.SerialCircuit;
import model.components.Component;
import model.source.*;

public class CircuitController {

    public static final int MAX_ELEMENT = 5;
    public static final int BASE_VOLTAGE = 12;
    public static final int BASE_FREQUENCY = 100;

    private Circuit circuit = new SerialCircuit(BASE_VOLTAGE);    //Default source

    public CircuitController() {}

    public void changeSourceAC(){
        if(circuit.getSource() instanceof SourceDC){
            circuit.setSource(new SourceAC(BASE_VOLTAGE, BASE_FREQUENCY));
        }
    }

    public void changeSourceDC(){
        if(circuit.getSource() instanceof SourceAC){
            circuit.setSource(new SourceDC(BASE_VOLTAGE));
        }
    }

    public void setDCVoltage(double voltage){
        circuit.setSource(new SourceDC(voltage));
    }

    public void setACVoltage(double voltage, double frequency){
        circuit.setSource(new SourceAC(voltage,frequency));
    }

    public void setSerial(){
        if(!(circuit instanceof SerialCircuit)){
            circuit = new SerialCircuit(circuit);
        }
    }

    public void setParallel() {
        if (!(circuit instanceof ParallelCircuit)) {
            circuit = new ParallelCircuit(circuit);
        }
    }

    public String addComponent(String type, double value){
        if(circuit.canAddElement()){
            Component c = null;
            switch(type){

                case "R":
                    c = circuit.addResistor(value);
                    break;
                case "I":
                    c = circuit.addInductor(value);
                    break;
                case "C":
                    c = circuit.addCapacitor(value);
                    break;

            }

            if(c != null) {
                String componentName = c.getName();
                return componentName;
            }
        }
        return null;
    }

    public boolean updateComponentValue(String name, double newValue){
        return circuit.updateComponentValue(name, newValue);
    }

    public boolean removeComponent(String name){
        return circuit.deleteComponent(name);
    }

    public void clearComponents(){
        circuit.clearComponent();
    }

    public void calculate(){
        circuit.calculate();
        circuit.display();
    }

}
