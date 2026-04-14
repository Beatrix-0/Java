package bd.edu.seu.practiceproject.Model;

public class Product {
    private String choice ;
    private String birthday ;
    private int quantity ;
    private double price ;

    public Product(){};

    public String getChoice() {
        return choice;
    }

    public void setChoice(String choice) {
        this.choice = choice;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Product(String choice , String birthday , int quantity , double price){
        this.choice = choice;
        this.birthday = birthday;
        this.quantity = quantity;
        this.price = price;
    }

}
