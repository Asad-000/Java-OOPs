import java.util.Scanner;
import java.util.ArrayList;

class Laptop {
    private String brand;
    private String model;
    private double price;
    private int stock;

    public Laptop() {

    }
    public Laptop(String brand, String model, double price, int stock) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.stock = stock;
    }
    public Laptop(Laptop l) {
        this.brand = l.brand;
        this.model = l.model;
        this.price = l.price;
        this.stock = l.stock;
    }
    public void setInfo(String brand, String model, double price, int stock) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.stock = stock;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public double getPrice() {
        return price;
    }
    public int getStock() {
        return stock;
    }
    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Stock: " + stock);
        System.out.println("-------------------------");
    }
    public void destroy() {
        System.out.println("Laptop " + brand + " " + model + " is being removed");
    }
}

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Laptop> laptops = new ArrayList<>();

        System.out.print("How many laptops are Added: ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++) {
            System.out.println("\nLaptop " + i + " Details:");
            System.out.print("Brand: ");
            String brand = sc.next();
            System.out.print("Model :");
            String model = sc.next();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            System.out.print("Stock: ");
            int stock = sc.nextInt();
            System.out.println();

            laptops.add(new Laptop(brand, model, price, stock));
        }

        System.out.println("\nCoping first Laptops: ");
        Laptop copyLaptop = new Laptop(laptops.get(1));
        laptops.add(copyLaptop);

        System.out.println("\nAll laptops: ");
        for(Laptop l : laptops) {
            l.display();
        }
        System.out.println("\nRemoving Laptops: ");
        for(Laptop l : laptops) {
            l.destroy();
        }

        sc.close();
    }
}