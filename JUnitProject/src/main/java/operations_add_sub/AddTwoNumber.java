
package operations_add_sub;

public class AddTwoNumber {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int b, int c) {
        return b - c;
    }
    public int mul(int b, int c) {
        return b * c;
    }
    public int div(int b, int c) {
        return b / c;
    }

    public static void main(String[] args) {

        AddTwoNumber calc = new AddTwoNumber();

        int result1 = calc.add(2, 3);
        int result2 = calc.subtract(2, 3);
        int result4 = calc.mul(2 , 10);
        int result3 = calc.div(10, 5);


        System.out.println("Result: " + result1);
        System.out.println("Result: " + result2);
        System.out.println("Result: " + result3);
        System.out.println("Result: " + result4);

    }
}
