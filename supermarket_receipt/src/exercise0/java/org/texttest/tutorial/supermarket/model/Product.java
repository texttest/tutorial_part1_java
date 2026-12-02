package org.texttest.tutorial.supermarket.model;

import java.util.Objects;

public class Product {
    private final String name;
    private final ProductUnit unit;
    private final String quantityType;

    public Product(String name, ProductUnit unit) {
        this(name, unit, null);
    }

    /**
     * @param quantityType printed after the quantity of a loose weight product on the receipt, e.g. " kg"
     */
    public Product(String name, ProductUnit unit, String quantityType) {
        this.name = name;
        this.unit = unit;
        this.quantityType = unit == ProductUnit.Kilo ? " KG" : quantityType == null ? "" : quantityType;
    }

    public String getName() {
        return name;
    }


    public ProductUnit getUnit() {
        return unit;
    }

    public String getQuantityType() {
        return quantityType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name) &&
                unit == product.unit;
    }

    @Override
    public int hashCode() {

        return Objects.hash(name, unit);
    }
}
