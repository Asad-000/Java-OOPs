class Programming_Language {
    private String language;

    public Programming_Language() {
        this.language = "JAVA";
    }
    public Programming_Language(String language) {
        this.language = language;
    }
    public void display() {
        System.out.println(this.language);
    }
}
public class Task3 {
    public static void main(String[] args) {
        Programming_Language p1 = new Programming_Language();
        Programming_Language p2 = new Programming_Language("C");

        p1.display();
        p2.display();
    }
}