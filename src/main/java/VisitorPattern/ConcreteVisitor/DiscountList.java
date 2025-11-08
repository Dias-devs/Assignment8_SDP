package VisitorPattern.ConcreteVisitor;

import VisitorPattern.ConcreteElement.Perfume;
import VisitorPattern.ConcreteElement.Stove;
import VisitorPattern.ConcreteElement.Toy;
import VisitorPattern.Interface.Visitor;

public class DiscountList implements Visitor {
    @Override
    public void visitPerfume(Perfume perfume) {
        System.out.println(perfume.getName() + ": 30% OFF (" + perfume.getPrice() * 0.70 + "$)");
    }

    @Override
    public void visitToy(Toy toy) {
        System.out.println(toy.getName() + ": 50% OFF (" + toy.getPrice() * 0.50 + "$)");
    }

    @Override
    public void visitStove(Stove stove) {
        System.out.println(stove.getName() + ": No Discounts (" + stove.getPrice() + "$)");
    }
}