class reviseArithmaticOperations
{
public static void main(String[] args)
{
int a=2;

int b=3;

final int c=4;

System.out.print("Initial value of a is :" +a+"\n");

System.out.print("Initial value of b is :" +b+"\n");

System.out.print("Initial value of c is :" +c+"\n");

int sum=a+b;

System.out.print("Addition of a and b gives:" +sum +"\n");

int diff=a-b;

System.out.print("Difference of a and b is :" +diff +"\n");

int product=a*b;

System.out.print("Product of a and b is :" +product+"\n");

int div=a/b;

System.out.print("Division of a and b is :" +div +"\n");

//c=+1;

System.out.print("Increment of final variable c gives error : ArithmeticOperators.java:31: error: cannot assign a value to final variable c \n");

}
}