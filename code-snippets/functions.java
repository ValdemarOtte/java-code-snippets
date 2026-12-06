public class Main {
    public static void print_hello_world() {
        System.out.println("Hello World");
    }
    public static int add(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println("Functions");
        print_hello_world();
        int value = add(5, 7);
        System.out.println(value);
    }
}