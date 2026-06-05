import java.util.Scanner;

public class A_ClassObj
{
    public static void main(String[] arg)
    {
        int a, b, c, d;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number : ");
        a = sc.nextInt();

        System.out.print("Enter second number : ");
        b = sc.nextInt();

        System.out.print("Enter Third number : ");
        c = sc.nextInt();

        d = a + b - c;

        System.out.println("Result is : " + d);

        sc.close();
    }
}