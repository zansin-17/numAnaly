#include<stdio.h>
#include<math.h>


int main()
{
  double x,x1,a = 1,b = -8000 , c = 1;
  float  x2,x3,a1 =1,b1 = -8000, c1 = 1;

  x = -b +sqrt(pow(b,2) - 4*a*c)/2*a;
  x1 = -b - sqrt(pow(b,2) - 4*a*c)/2*a;
  x2 = -b +sqrt(pow(b,2) - 4*a*c)/2*a;
  x3 = -b - sqrt(pow(b,2) - 4*a*c)/2*a;
  
  printf("double x :%f\n",x);
  printf("double x1 :%f\n",x1);
  printf("float x2 :%f\n",x2);
  printf("float x3 :%f\n",x3);
  return 0;
}
