package VisitorPattern.ConcreteVisitor;

import VisitorPattern.ConcreteElement.Perfume;
import VisitorPattern.ConcreteElement.Stove;
import VisitorPattern.ConcreteElement.Toy;
import VisitorPattern.Interface.Visitor;

public class ProductList implements Visitor {
    @Override
    public void visitPerfume(Perfume perfume) {
        System.out.println(perfume.getInfo());
    }

    @Override
    public void visitToy(Toy toy) {
        System.out.println(toy.getInfo());
    }

    @Override
    public void visitStove(Stove stove) {
        System.out.println(stove.getInfo());
    }
}