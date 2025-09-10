package app.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Custumer {
    private int id;
    private String name;
    private boolean active;
    private  List<Product> products = new ArrayList<>(); // sozdaem korzinu dlya polzovatelya , final eto konstanta
public  Custumer() {
}

    public Custumer(String name) {
        this.name = name;
    }

    public Custumer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public List<Product> getProducts() {
        return products;
    }


    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Custumer custumer = (Custumer) o;
        return id == custumer.id && active == custumer.active && Objects.equals(name, custumer.name) && Objects.equals(products, custumer.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, active, products);
    }

    @Override
    public String toString() {
        return String.format("pokupatel: id - %d,imya - %s,activen - %b,list pokupok - %s"
                ,id,name,active,products);
    }
}
