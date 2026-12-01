/**
 * Numerical Analysis. Exercise 02.
 */
public class ex02 {
    public static void main(String[] args) {
        new QuadEquation().evaluate();
        new Cancellation().evaluate();
    }
}

class QuadEquation {
    void evaluate() {
        float a = 1.0f;
        float b = -8000.0f;
        float c = 1.0f;

        // Single Precision (float)
        float discriminantF = b * b - 4 * a * c;
        float root1F = (-b + (float) Math.sqrt(discriminantF)) / (2 * a);
        float root2F = (-b - (float) Math.sqrt(discriminantF)) / (2 * a);

	System.out.printf("a = %.1f b = %.1f c = %.1f\n",a,b,c );
        System.out.print("Single Precision:");
        System.out.printf("x1 = %.1f, x2 = %.7e\n", root1F, root2F);

        // Double Precision (double)
        double aD = 1.0;
        double bD = -8000.0;
        double cD = 1.0;

        double discriminantD = bD * bD - 4 * aD * cD;
        double root1D = (-bD + Math.sqrt(discriminantD)) / (2 * aD);
        double root2D = (-bD - Math.sqrt(discriminantD)) / (2 * aD);

        System.out.print("Double Precision:");
        System.out.printf("x1 = %.12f, x2 = %.16e\n\n", root1D, root2D);
    }
}

class Cancellation {
    void evaluate() {
        double x1 = 1e12;
        double result1 = Math.log(x1 + 1) - Math.log(x1);
        double result1Alt = Math.log(1 + 1 / x1);

        System.out.println("ln(x + 1) - ln(x):");
        System.out.printf("x =  %.1e : %.15e\n", x1, result1);
	System.out.printf("x =  %.1e : %.15e\n", x1, result1Alt);

	double x2 = 1e9;
        double result2 = Math.sqrt(x2 * x2 + 1) - x2;
        double result2Alt = 1 / (Math.sqrt(x2 * x2 + 1) + x2);

        System.out.println("\nsqrt(x^2 + 1) - x:");
        System.out.printf("x = %.1e : %.15e\n", x2, result2);
	System.out.printf("x = %.1e : %.15e\n", x2, result2Alt);

	double x3 = Math.toRadians(44.999999999999);
	double xdig = 44.999999999999;
        double result3 = Math.pow(Math.cos(x3), 2) - Math.pow(Math.sin(x3), 2);
        double result3Alt = Math.cos(2 * x3);

        System.out.println("\ncos^2(x) - sin^2(x):");
        System.out.printf("x = %.12f, : %.16e\n", xdig, result3);
	System.out.printf("x = %.12f, : %.16e\n", xdig, result3Alt);
    }
}
