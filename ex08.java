
public class ex08 {

    public static double exactDerivative(double x) {
        return Math.cos(x);
    }

    public static double forwardDifference(double x, double h) {
        return (Math.sin(x + h) - Math.sin(x)) / h;
    }

    public static double centralDifference(double x, double h) {
        return (Math.sin(x + h) - Math.sin(x - h)) / (2 * h);
    }

     public static double f(double x) {
        return 1.0 / (x * x + 1);
    }

    
    public static double trapezoidalRule(double a, double b, int n) {
        double h = (b - a) / n;
        double sum = 0.5 * (f(a) + f(b));
        for (int i = 1; i < n; i++) {
            sum += f(a + i * h);
        }
        return sum * h;
    }

   
    public static double simpsonsRule(double a, double b, int n) {
        if (n % 2 == 1) n++; 
        double h = (b - a) / n;
        double sum = f(a) + f(b);
        
    
        for (int i = 1; i < n; i++) {
            if (i % 2 == 0) {
                sum += 2 * f(a + i * h);
            } else {
                sum += 4 * f(a + i * h);
            }
        }
        return sum * h / 3;
    }


    public static void main(String[] args) {

	double [] points ={0, 0.1*Math.PI,0.2*Math.PI, 0.3*Math.PI, 0.4*Math.PI , 0.5*Math.PI};
	double h = 0.025 * Math.PI;

	System.out.println("Forward difference");
	
	for (int i = 0 ; i < 6 ; ++i) {
	    
	    double forwardResult = forwardDifference(points[i], h);
	    double forwardError = forwardResult - exactDerivative(points[i]);
            System.out.printf("x = 0.%d PI Deriv = %.6f Error = %.6f\n", i, forwardResult, forwardError);
	}

	System.out.println("Central difference");
	
	for (int i = 0 ; i < 6; ++i) {
	    double centralResult = centralDifference(points[i], h);
            double centralError = centralResult - exactDerivative(points[i]);
            System.out.printf("x = 0.%d PI Deriv = %.6f Error = %.6f\n", i, centralResult, centralError);
	}

	//Task2
	double a = 0;
	double b = 1;
	int n = 24;

	double exactValue = Math.PI / 4;

	double trapezoidalResult = trapezoidalRule(a, b, n);
        double trapezoidalError = trapezoidalResult - exactValue;
        double trapezoidalRelativeError = (trapezoidalError / exactValue) * 100;

	double simpsonsResult = simpsonsRule(a, b, n);
        double simpsonsError = simpsonsResult - exactValue;
        double simpsonsRelativeError = (simpsonsError / exactValue) * 100;

	System.out.println("Numerical integration");
	System.out.println("I = Integral(1/(x^2+1)), limits: [0,1]");
       
        System.out.println("Trapezoidal rule, nsub = 24");
        System.out.printf("I = %.11f Error = %.7e R = %.2e\n", trapezoidalResult, trapezoidalError, trapezoidalRelativeError);

	System.out.println("Simpson 1/3 rule, nsub = 24");
        System.out.printf("I = %.11f Error = %.7e R = %.2e\n", simpsonsResult, simpsonsError, simpsonsRelativeError);
    
	
    }
}

