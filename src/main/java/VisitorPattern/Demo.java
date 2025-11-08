package VisitorPattern;

import VisitorPattern.ConcreteElement.Perfume;
import VisitorPattern.ConcreteElement.Stove;
import VisitorPattern.ConcreteElement.Toy;
import VisitorPattern.ConcreteVisitor.DiscountList;
import VisitorPattern.ConcreteVisitor.ProductList;

public class Demo {
    public static void main(String[] args) {
        DiscountList discountList = new DiscountList();
        ProductList productList = new ProductList();

        Perfume perfume = new Perfume("Tobacco Vanille", 289.99, "Tom Ford");
        Stove stove = new Stove("Richmond Deluxe", 4999.99, "Feefo");
        Toy toy = new Toy("\"Storm\" Collection", 30.50, "Transportation");

        perfume.accept(productList);
        perfume.accept(discountList);
        System.out.println("\n-------------------------------------------------");
        stove.accept(productList);
        stove.accept(discountList);
        System.out.println("\n-------------------------------------------------");
        toy.accept(productList);
        toy.accept(discountList);
    }
}