package gr.aueb.dt;

public class Main {

    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int result = 0;

        result = add(a, b);
        System.out.println("Result:" + result);
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
