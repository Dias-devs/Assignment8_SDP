package VisitorPattern.Interface;

import VisitorPattern.ConcreteElement.Perfume;
import VisitorPattern.ConcreteElement.Stove;
import VisitorPattern.ConcreteElement.Toy;

public interface Visitor {
    void visitPerfume(Perfume perfume);
    void visitToy(Toy toy);
    void visitStove(Stove stove);
}