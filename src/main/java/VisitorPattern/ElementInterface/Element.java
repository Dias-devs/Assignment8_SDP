package VisitorPattern.ElementInterface;

import VisitorPattern.Interface.Visitor;

public interface Element {
    String getInfo();
    void accept(Visitor visitor);
}