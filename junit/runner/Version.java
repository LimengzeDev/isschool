package junit.runner;

public class Version {
    public static String id() {
        return "4.12";
    }

    private Version() {
    }

    public static void main(String[] strArr) {
        System.out.println(id());
    }
}