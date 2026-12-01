#include <stdio.h>
#include <float.h> 
#include <math.h>
int main() {
    
    double epsilon = 1.0;
    double temp;

    
    do {
        epsilon /= 2.0; 
        temp = 1.0 - epsilon;
    } while (temp < 1.0);

    double f = 1.0 - 2.0*epsilon;

   
    double largest = f;
    while (!isinf(largest * 2.0)) { 
        largest *= 2.0;
    }


    printf("Negative Machine Precision: %.16E\n", epsilon);
    printf("Largest Number: %.16E\n", largest);

    return 0;
}
