public class Main {
    public static void main(String[] args) {

    }
}

class Product{
    int id;
    String name;
    int price;

    public Product(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getPrice(){
        return price;
    }
}

class DigitalProduct extends Product{
    public DigitalProduct(int id, String name, int price) {
        super(id, name, price);
    }



    public int getPrice(){
        return price;
        }
}


