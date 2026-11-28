package model;

public class Complex {

    public double real;
    public double img;

    public  Complex(double real, double img) {
        this.real = real;
        this.img = img;
    }

    public double module2(){
        return this.real * this.real +  this.img * this.img;
    }

    public Complex addComplex(Complex b){
        return new Complex(this.real+b.real,this.img+b.img);
    }

    public Complex addComplex(double b){
        return new Complex(this.real+b,this.img);
    }

    public Complex minusComplex(Complex b){
        return new Complex(this.real-b.real,this.img-b.img);
    }

    public Complex minusComplex(double b){
        return new Complex(this.real-b,this.img);
    }

    public Complex multiplyComplex(Complex b) {
        double m = this.real * b.real - this.img * b.img;
        double n = this.real * b.img + this.img * b.real;
        return new Complex(m,n);
    }

    public Complex multiplyComplex(double b) {
        return new Complex(this.real*b,this.img*b);
    }

    public Complex divideComplex(Complex b){
        Complex c = new Complex(b.real,-b.img);
        return (this.multiplyComplex(c)).divideComplex(b.module2());
    }

    public Complex divideComplex(double b) {
        return new Complex(this.real/b,this.img/b);
    }

    @Override
    public String toString(){
        if (real != 0) {
            if (img < 0) {
                return this.real + " - " + -this.img + "i";
            }
            else if (img > 0) {
                return this.real + " + " + this.img + "i";
            }
            else {
                return "" + this.real;
            }
        }
        else {
            if (this.img != 0) return this.img + "i";
            else return "" + this.img;
        }
    }



}
