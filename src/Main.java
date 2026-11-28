import model.circuit.Circuit;
import model.circuit.*;
import model.components.Component;

public class Main {

    public static void main(String[] args) {
        System.out.println("\n=== 7. Overload (>5) & Delete/Re-add Naming ===");
        Circuit limitTest = new ParallelCircuit(10);
        for (int k = 1; k <= 6; k++) {
            Component added = limitTest.addResistor(100);
            System.out.println("Add #" + k + ": " + added); // #6 should be false
        }
        limitTest.deleteComponent("R2");
        System.out.println("Add after delete: " + limitTest.addInductor(0.01));// should be true (L7)
        limitTest.calculate();
        limitTest.display(); // Expected: Short circuited, Error component : L7
    }

}