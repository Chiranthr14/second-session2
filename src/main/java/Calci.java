public class Calci {
    public int add(int a, int b) { return a + b; }
    public int sub(int a, int b) { return a - b; }
    public int mul(int a, int b) { return a * b; }
    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calci c = new Calci();
        System.out.println("Simple Calculator");
        System.out.println("10 + 5 = " + c.add(10, 5));
        System.out.println("10 - 5 = " + c.sub(10, 5));
        System.out.println("10 * 5 = " + c.mul(10, 5));
        System.out.println("10 / 5 = " + c.div(10, 5));
    }
}