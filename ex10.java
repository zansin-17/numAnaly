public class ex10 {

    
    public static double[][] solveLiebmann(double h, double tol) {
        int n = (int) (1 / h) + 1;
        double[][] u = new double[n][n];
        double rhs = -2 * h * h;

        int iterCount = 0;
        double maxDiff;

        do {
            maxDiff = 0;
            for (int i = 1; i < n - 1; i++) {
                for (int j = 1; j < n - 1; j++) {
                    double newU = 0.25 * (u[i + 1][j] + u[i - 1][j] + u[i][j + 1] + u[i][j - 1] - rhs);
                    maxDiff = Math.max(maxDiff, Math.abs(newU - u[i][j]));
                    u[i][j] = newU;
                }
            }
            iterCount++;
        } while (maxDiff > tol);

        System.out.println("Liebmann method: iter = " + iterCount);
        return u;
    }

  
    public static double[][] solveSOR(double h, double tol, double omega) {
        int n = (int) (1 / h) + 1;
        double[][] u = new double[n][n];
        double rhs = -2 * h * h;

        int iterCount = 0;
        double maxDiff;

        do {
            maxDiff = 0;
            for (int i = 1; i < n - 1; i++) {
                for (int j = 1; j < n - 1; j++) {
                    double newU = 0.25 * (u[i + 1][j] + u[i - 1][j] + u[i][j + 1] + u[i][j - 1] - rhs);
                    newU = omega * newU + (1 - omega) * u[i][j];
                    maxDiff = Math.max(maxDiff, Math.abs(newU - u[i][j]));
                    u[i][j] = newU;
                }
            }
            iterCount++;
        } while (maxDiff > tol);

        System.out.println("SOR method: iter = " + iterCount);
        return u;
    }

    public static void main(String[] args) {
        double tol = 1.0e-10;
        double omega = 1.6;

        double h1 = 0.1;
        double[][] u1 = solveLiebmann(h1, tol);
        int n1 = (int) (1 / h1) + 1;
        System.out.println("Liebmann method");
        System.out.println("n = " + (n1 - 1) + "   h = " + h1);
        for (int i = 0; i < n1; i++) {
            double x = i * h1;
            System.out.printf("x = %.2f   u = %.5f%n", x, u1[n1 / 2][i]);
        }

       
        double[][] u2 = solveSOR(h1, tol, omega);
        System.out.println("SOR method ,overrelaxation factor = " + omega);
        System.out.println("n = " + (n1 - 1) + "   h = " + h1);
        for (int i = 0; i < n1; i++) {
            double x = i * h1;
            System.out.printf("x = %.2f   u = %.5f%n", x, u2[n1 / 2][i]);
        }

       
        double h2 = 0.05;
        double[][] u3 = solveLiebmann(h2, tol);
        int n2 = (int) (1 / h2) + 1;
        System.out.println("Liebmann method");
        System.out.println("n = " + (n2 - 1) + "   h = " + h2);
        for (int i = 0; i < n2; i++) {
            double x = i * h2;
            System.out.printf("x = %.2f   u = %.5f%n", x, u3[n2 / 2][i]);
        }

      
        double[][] u4 = solveSOR(h2, tol, omega);
        System.out.println("SOR method ,overrelaxation factor =" + omega);
        System.out.println("n = " + (n2 - 1) + "   h = " + h2);
        for (int i = 0; i < n2; i++) {
            double x = i * h2;
            System.out.printf("x = %.2f   u = %.5f%n", x, u4[n2 / 2][i]);
        }
    }
}
