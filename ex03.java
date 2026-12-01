/**
 * Numerical Analysis. Exercise 03.
 */
public class ex03 {

    static double errorTolerance = 1e-7;

    public static void main(String[] args) {

        System.out.println();
        System.out.println("f(x) = x^3 - 3*x^2 + 2*x - 0.2 = 0");

        new Bisection().solve();
        new Newton().solve();

    }

    static double f(double x) {
        return x * x * x - 3 * x * x + 2 * x - 0.2;
    }

    static double fprime(double x) {
        return 3 * x * x - 6 * x + 2;
    }
}

class Bisection {

    void solve() {
        System.out.println();
        System.out.println("Bisection method");

        double xneg = 1.5;
        double xpos = 3.0;
        double x = 0;
        int iteration = 0;

        while ((xpos - xneg) > ex03.errorTolerance) {
            x = (xneg + xpos) / 2;
            iteration++;
            System.out.printf("Iteration %3d    x = %11.7f\n", iteration, x);

            if (ex03.f(x) == 0) {
                break;
            } else if (ex03.f(xneg) * ex03.f(x) < 0) {
                xpos = x;
            } else {
                xneg = x;
            }
        }

    }
}

class Newton {

    void solve() {
        System.out.println();
        System.out.println("Newton's method");

        double x = 3.0;
        int iteration = 0;

        while (Math.abs(ex03.f(x)) > ex03.errorTolerance) {
            x = x - ex03.f(x) / ex03.fprime(x);
            iteration++;
            System.out.printf("Iteration %3d    x = %11.7f\n", iteration, x);
        }

        
    }
}
