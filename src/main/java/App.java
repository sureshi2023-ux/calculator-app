public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        System.out.println("Calculator App Running...");
        System.out.println("2 + 3 = " + add(2, 3));
        System.out.println("5 - 2 = " + sub(5, 2));
    }
}