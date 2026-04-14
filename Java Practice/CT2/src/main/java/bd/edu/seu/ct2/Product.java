package bd.edu.seu.ct2;

public class Product {
    private String name;
    private String id;
    private double price;
    private int unit;
    private double total;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getUnit() {
        return unit;
    }

    public void setUnit(int unit) {
        this.unit = unit;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    Product(String name, String id, double price, int unit, double total) {
        this.name = name;
        this.id = id;
        this.price = price;
        this.unit = unit;
        this.total = total;
    }
}
