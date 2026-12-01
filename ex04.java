import java.util.Scanner;

public class ex04 {

   
    public static double[] solve(double[][] A, double[] b) {
        int n = b.length;
        double[][] Ab = new double[n][n + 1];

        for (int i = 0; i < n; i++) {
            System.arraycopy(A[i], 0, Ab[i], 0, n);
            Ab[i][n] = b[i];
        }

	//Forward elimination
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double factor = Ab[j][i] / Ab[i][i];
		Ab[j][i] = 0;
                for (int k = i; k <= n; k++) {
                    Ab[j][k] -= factor * Ab[i][k];
                }
            }
        }

	//Back substitution
        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            x[i] = Ab[i][n];
            for (int j = i + 1; j < n; j++) {
                x[i] -= Ab[i][j] * x[j];
            }
            x[i] /= Ab[i][i];
        }

        return x;
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("行列のサイズを入力: ");
        int n = scanner.nextInt();

      
        double[][] A = new double[n][n];
        System.out.println(n + "x" + n + " の行列 A を行ごとに入力してください:");
        for (int i = 0; i < n; i++) {
            System.out.print("行 " + (i + 1) + ": ");
            for (int j = 0; j < n; j++) {
                A[i][j] = scanner.nextDouble();
            }
        }

       
        double[] b = new double[n];
        System.out.println("ベクトル b を入力してください（各要素はスペースで区切る）:");
        for (int i = 0; i < n; i++) {
            b[i] = scanner.nextDouble();
        }

        
        double[] solution = solve(A, b);

        
        System.out.println("解 x:");
        for (int i = 0; i < n; i++) {
            System.out.printf("x[%d] = %.4f%n", i + 1, solution[i]);
        }

        scanner.close();
    }
}
