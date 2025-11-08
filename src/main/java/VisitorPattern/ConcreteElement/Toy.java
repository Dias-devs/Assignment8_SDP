package VisitorPattern.ConcreteElement;

import VisitorPattern.ElementInterface.Element;
import VisitorPattern.Interface.Visitor;

public class Toy implements Element {
    private final String name;
    private final double price;
    private final String type;

    public Toy(String name, double price, String type) {
        this.name = name;
        this.price = price;
        this.type = type;
    }

    @Override
    public String getInfo() {
        return "\nName: " + name +
                "\nPrice: " + price + "$" +
                "\nType: " + type;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitToy(this);
    }
}
