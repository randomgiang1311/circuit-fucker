package controller;

import model.circuit.Circuit;
import model.circuit.ParallelCircuit;
import model.circuit.SerialCircuit;
import model.components.Component;
import model.source.*;

public class CircuitController {

    private static final int MAX_ELEMENT = 5;
    private static final double BASE_VOLTAGE = 12;
    private static final double BASE_FREQUENCY = 100;

    private Circuit circuit = new SerialCircuit(BASE_VOLTAGE);    //Default source

    private static final CircuitController INSTANCE = new CircuitController();

    private CircuitController() {}

    public static CircuitController getInstance() {
        return INSTANCE;
    }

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

    public boolean setSourceVoltage(double voltage){
        try{
            circuit.getSource().setVoltage(voltage);
            return true;
        }
        catch(IllegalArgumentException e){
            return false;
        }
    }

    public boolean setSourceFrequency(double frequency){
        if(circuit.getSource() instanceof SourceAC){

            try{
                ((SourceAC) circuit.getSource()).setFrequency(frequency);
                return true;
            }
            catch(IllegalArgumentException e){
                return false;
            }

        }

        return false;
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
        if(!circuit.canAddComponent()) return null;

        try {
            Component c = switch (type) {
                case "R" -> circuit.addResistor(value);
                case "C" -> circuit.addCapacitor(value);
                case "L" -> circuit.addInductor(value);
                default  -> null;
            };
            if(c!=null) return c.getName();
            else return null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public boolean updateComponentValue(String name, double newValue){
        try{
            return circuit.updateComponentValue(name, newValue);
        }
        catch (IllegalArgumentException e){
            return false;
        }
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
