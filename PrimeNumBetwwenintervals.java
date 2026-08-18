import java.util.Scanner;
class PrimeNumsBetweenIntervals.java
{
 public static void main(String args[])
 {
int n1,n2;
Scanner s=new Scanner(System.in);
System.out.print("Lower bound of an Interval = 10 ");
n1=s.nextInt();
System.out.print("Upper bound of an Interval= 20");
n2=s.nextInt();
s.close();
System.out.println("Prime Numbers Between Intervals 10 and 20 Are 11 13 17 19");
for (int i = n1; i <= n2; i++)
{
 int c = 0;
 for (int j = 1; j <= i; j++)
 {
 if (i % j == 0)
 c++;
 }
 if (c == 2)
System.out.print(i+" ");
 }
 }
}