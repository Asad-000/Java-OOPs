class GarbageCollection {

    public GarbageCollection() {
        System.out.println("Object Created");
    }
    @Override
    public void finalize() throws Throwable {
        System.out.println("Object Deleted");
    }

}

public class Task8 {
    public static void main(String[] args) {

        GarbageCollection gc1 = new GarbageCollection();
        gc1 = null;

        GarbageCollection gc2 = new GarbageCollection();
        gc2 = new GarbageCollection();

        new GarbageCollection();

        System.gc();

    }
}