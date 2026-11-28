package model.circuit;

import model.Complex;

public class ElementData {

    private String name;
    private Complex u;
    private Complex i;
    private Complex r;

    public ElementData(String name){
        this.name = name;
        this.u = null;
        this.i = null;
        this.r = null;
    }

    public ElementData(String name, Complex U, Complex I, Complex R) {
        this.name = name;
        this.u = U;
        this.i = I;
        this.r = R;
    }

    public String getName() { return name; }
    public Complex getU() { return u; }
    public Complex getI() { return i; }
    public Complex getR() { return r; }

    public void setU(Complex U) { this.u = U; }
    public void setI(Complex I) { this.i = I; }
    public void setR(Complex R) { this.r = R; }

}
