package source;

public class SourceAC extends Source{
	private double frequency;
	
	public SourceAC(double voltage,double frequency) {
		super(voltage);
		this.frequency = frequency;
	}

	public double getFrequency() {
		return frequency;
	}

	public void setFrequency(double frequency) {
		this.frequency = frequency;
	}
	
}
