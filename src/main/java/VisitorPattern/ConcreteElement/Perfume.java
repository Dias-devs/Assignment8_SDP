package VisitorPattern.ConcreteElement;

import VisitorPattern.ElementInterface.Element;
import VisitorPattern.Interface.Visitor;

public class Perfume implements Element {
    private final String name;
    private final double price;
    private final String brand;

    public Perfume(String name, double price, String brand) {
        this.name = name;
        this.price = price;
        this.brand = brand;
    }

    @Override
    public String getInfo() {
        return "\nName: " + name +
                "\nPrice: " + price + "$" +
                "\nBrand: " + brand;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitPerfume(this);
    }
}