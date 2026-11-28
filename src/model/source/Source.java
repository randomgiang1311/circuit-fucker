package model.source;

public abstract class Source {

    private double voltage;

    public Source(){
        this.voltage = 0.0;
    }

    public Source(double voltage){
        this.voltage = voltage;
    }

    public double getVoltage(){
        return this.voltage;
    }

    public void setVoltage(double voltage){
        if(voltage < 0){
            throw new IllegalArgumentException("Voltage cannot be negative");
        }
        this.voltage = voltage;
    }


}
