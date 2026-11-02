package uk.ac.westminster.products_api;

public abstract class Product {

    private Long id;
    public void setId(Long id) {
        this.id = id;
    }

    private String name;
    public void setName(String name) {
        this.name = name;
    }

    private double price;
    public void setPrice(double price){ this.price = price; }

    public Product() {}


    public Product (Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;

    }
// if there are no get methode for a field, it is never called hence the field is skipped

    public Long getId() { return id;}

    public String getName() { return name; }

    public double getPrice() { return price; }

    public abstract String getSummary();

}
