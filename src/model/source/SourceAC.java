package model.source;

public class SourceAC extends Source {

    private double frequency;

    public SourceAC(){
        super();
        this.frequency = 0.0;
    }

    public SourceAC(double voltage, double frequency){
        super(voltage);
        if(frequency <= 0){
            throw new IllegalArgumentException("Frequency cannot be negative or 0");
        }
        this.frequency = frequency;
    }

    public double getFrequency() {
        return frequency;
    }

    public void setFrequency(double frequency) {
        this.frequency = frequency;
    }

}
