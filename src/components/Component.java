package components;
import complex_num.*;

public abstract class Component {
	protected String name;
	protected Complex voltage;
	protected Complex curr_intensity;
	protected Complex resistance;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Complex getVoltage() {
		return voltage;
	}
	public void setVoltage(Complex voltage) {
		this.voltage = voltage;
	}
	public Complex getCurr_intensity() {
		return curr_intensity;
	}
	public void setCurr_intensity(Complex curr_intensity) {
		this.curr_intensity = curr_intensity;
	}
	public Complex getResistance() {
		return resistance;
	}
	public void setResistance(Complex resistance) {
		this.resistance = resistance;
	}
	
	
}
