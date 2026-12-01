package model.circuit;

public class CalculationResult {

    private final boolean isShort;
    private final int errorComponentCount;
    private final int componentCount;
    private final String[] errorComponents;
    private final String[] components;
    private final String[] voltages;
    private final String[] currents;
    private final String[] resistances;
    private final String eqResistance;

    public CalculationResult(boolean isShort,
                             int errorComponentCount,
                             int componentCount,
                             String[] errorComponents,
                             String[] components,
                             String[] voltages,
                             String[] currents,
                             String[] resistances,
                             String eqResistance) {
        this.isShort = isShort;
        this.errorComponentCount = errorComponentCount;
        this.componentCount = componentCount;
        this.errorComponents = errorComponents;
        this.components = components;
        this.voltages = voltages;
        this.currents = currents;
        this.resistances = resistances;
        this.eqResistance = eqResistance;
    }

    public boolean isShort() {
        return isShort;
    }

    public int getErrorComponentCount() {
        return errorComponentCount;
    }

    public int getComponentCount() {
        return componentCount;
    }

    public String[] getErrorComponents() {
        return errorComponents;
    }

    public String[] getComponents() {
        return components;
    }

    public String[] getVoltages() {
        return voltages;
    }

    public String[] getCurrents() {
        return currents;
    }

    public String[] getResistances() {
        return resistances;
    }

    public String getEqResistance() {
        return eqResistance;
    }
}
