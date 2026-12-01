
/**
 *  Numerical Analysis. Exercise 09
 *  ODE
 */
public class ex09 {

    public static void main(String[] args) {

	System.out.println();
	System.out.println("dy/dx = xy, a=0, b=1, y(a) = 1");
	System.out.println();

	ex09 e = new ex09();
	e.Euler(0.1);
	e.RungeKutta(0.1);
	e.Euler(0.01);
	e.RungeKutta(0.01);

    }

    static double f(double x,double y) { return x*y; }

    static double a=0, b=1, ya = 1;

    void Euler(double h) {
	double x = a, y = ya;
        while (x <= b) {
            y = y + h * f(x, y);
            x = x + h;
        }
	
	x = Math.pow(x,2);
	double yTheoretical = Math.exp(0.5 * x);
        double error = y - yTheoretical;

        System.out.printf("Euler:       h = %.3f  x = %.3f  y = %.8f  Error = %.4e%n", h, b, y, error);
    }

    void RungeKutta(double h) {
	double x = a, y = ya;
        while (x <= b) {
            double k1 = h * f(x, y);
            double k2 = h * f(x + h / 2, y + k1 / 2);
            double k3 = h * f(x + h / 2, y + k2 / 2);
            double k4 = h * f(x + h, y + k3);

            y = y + (k1 + 2 * k2 + 2 * k3 + k4) / 6;
            x = x + h;
        }
	x = Math.pow(x,2);
        double yTheoretical = Math.exp(0.5 * x);
        double error = y - yTheoretical;

        System.out.printf("Runge-Kutta: h = %.3f  x = %.3f  y = %.8f  Error = %.4e%n", h, b, y, error);
    }

}
