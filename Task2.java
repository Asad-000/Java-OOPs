class Book {
    private String title;
    private String author;
    private double price;

    public void setInfo(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public double getPrice() {
        return price;
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
}

public class Task2 {
    public static void main(String[] args) {
        Book b = new Book("Clean Code","Rober C. Martin", 1070.6);

        System.out.println("Book Title: " + b.getTitle());
        System.out.println("Book Author: " + b.getAuthor());
        System.out.println("Book Price: " + b.getPrice());
    }
}