import java.util.Scanner;
class Box {
    int width;
    int height;

    public Box(int width,int height) {
        if(width > 0 && height > 0) {
            this.width = width;
            this.height = height;
        } else {
            System.out.println("Height and Width must be Positive");
        }
    }

    public Box(int height) {
        Scanner sc = new Scanner(System.in);
        this.height = height;
        System.out.println("Enter width");
        this.width = sc.nextInt();
    }

    public Box() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter width");
        int width = sc.nextInt();
        System.out.println("Enter height");
        int height = sc.nextInt();
        this.width = width;
        this.height = height;
    }

    public void display() {
        System.out.println("Side of Box: " + width + height);
    }
}

public class Task1 {
    public static void main(String[] args) {
        Box b1 = new Box(4,6);
        b1.display();
        Box b2 = new Box(12);
        b2.display();
        Box b3 = new Box();
        b3.display();
    }
}
