package source;

public abstract class Source {
	private double voltage;
	
	public Source(double voltage) {
		this.voltage = voltage;
	}

	public double getVoltage() {
		return voltage;
	}

	public void setVoltage(double voltage) {
		this.voltage = voltage;
	}
}
