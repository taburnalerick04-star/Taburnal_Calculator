package com.example.taburnal_finalproject;

public class Calculator {

    double numOne, numTwo;

    public Calculator() {}

    public Calculator(double numOne, double numTwo) {
        this.numOne = numOne;
        this.numTwo = numTwo;
    }

    public double getSum() {
        return numOne + numTwo;
    }

    public double getDiff() {
        return numOne - numTwo;
    }

    public double getProd() {
        return numOne * numTwo;
    }

    public double getQou() {
        return numOne / numTwo;
    }
}
