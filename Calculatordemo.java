interface simplecalculator {
    int add(int a,int b);
int sub(int a, int b);
    int mul(int a, int b);
    int div(int a, int b);
}


interface AdvancedCalculator extends  simplecalculator {
    int modulus(int a, int b);
    int power(int a, int b);
}

interface ScientificCalculator extends AdvancedCalculator {
    double sin(int a);
    double cos(int a);
    double tan(int a);
    double log(int a);
    double sqrt(int a);
}

interface ProgrammerCalculator extends ScientificCalculator {
    String binary(int a);
    String octal(int a);
}

interface AllCalculator extends ProgrammerCalculator {
    int factorial(int a);
    void fibonacci(int n);
    int gcd(int a, int b);
    int lcm(int a, int b);
    int permutation(int n, int r);
    int combination(int n, int r);
    boolean prime(int a);
    boolean armstrong(int a);
    boolean palindrome(int a);
}

class Calculator implements AllCalculator {

    // Basic
    public int add(int a, int b) { return a + b; }
    public int sub(int a, int b) { return a - b; }
    public int mul(int a, int b) { return a * b; }
    public int div(int a, int b) { return b != 0 ? a / b : 0; }

    // Advanced
    public int modulus(int a, int b) { return a % b; }
    public int power(int a, int b) {
        int result = 1;
        for (int i = 1; i <= b; i++) result *= a;
        return result;
    }

    // Scientific
    public double sin(int a) { return Math.sin(Math.toRadians(a)); }
    public double cos(int a) { return Math.cos(Math.toRadians(a)); }
    public double tan(int a) { return Math.tan(Math.toRadians(a)); }
    public double log(int a) { return Math.log(a); }
    public double sqrt(int a) { return Math.sqrt(a); }

    // Programmer
    public String binary(int a) { return Integer.toBinaryString(a); }
    public String octal(int a) { return Integer.toOctalString(a); }

    // All Calculator
    public int factorial(int a) {
        int fact = 1;
        for (int i = 1; i <= a; i++) fact *= i;
        return fact;
    }

    public void fibonacci(int n) {
        int a = 0, b = 1;
        System.out.print("Fibonacci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }

    public int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    public int permutation(int n, int r) {
        return factorial(n) / factorial(n - r);
    }

    public int combination(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }

    public boolean prime(int a) {
        if (a <= 1) return false;
        for (int i = 2; i <= Math.sqrt(a); i++) {
            if (a % i == 0) return false;
        }
        return true;
    }

    public boolean armstrong(int a) {
        int temp = a, sum = 0, digits = String.valueOf(a).length();
        while (temp > 0) {
            int d = temp % 10;
            sum += Math.pow(d, digits);
            temp /= 10;
        }
        return sum == a;
    }

    public boolean palindrome(int a) {
        int temp = a, rev = 0;
        while (temp > 0) {
            int d = temp % 10;
            rev = rev * 10 + d;
            temp /= 10;
        }
        return rev == a;
    }
}

public class Calculatordemo{
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Add: " + calc.add(10, 5));
        System.out.println("Power: " + calc.power(2, 5));
        System.out.println("Sqrt: " + calc.sqrt(16));
        System.out.println("Binary: " + calc.binary(10));
        System.out.println("Factorial: " + calc.factorial(5));
        calc.fibonacci(7);
        System.out.println("Prime(17): " + calc.prime(17));
        System.out.println("Armstrong(153): " + calc.armstrong(153));
        System.out.println("Palindrome(121): " + calc.palindrome(121));
    }
}