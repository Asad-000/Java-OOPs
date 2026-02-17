class Holiday {
    String name;
    int day;
    String month;

    public Holiday(String name, int day, String month) {
        this.name = name;
        this.day = day;
        this.month = month;
    }

    public boolean inSameMonth(Holiday h) {
        if(this.month.equals(h.month)) {
            return true;
        } else {
            return false;
        }
    }

    public Holiday(Holiday h) {
        this.name = h.name;
        this.day = h.day;
        this.month = h.month;
    }
}

public class Task4 {
    public static void main(String[] args) {

        Holiday h1 = new Holiday("Independence Day", 14, "August");
        Holiday h2 = new Holiday(h1);

        if (h1.inSameMonth(h2)) {
            System.out.println("Both holidays are in the same month.");
        } else {
            System.out.println("Holidays are in different months.");
        }
    }
}
