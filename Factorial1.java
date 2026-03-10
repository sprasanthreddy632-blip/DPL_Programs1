import  java.util.Scanner;
public class Factorial1{
    public static void main (String[]args)
    {
        Factorial1 f =new Factorial1();
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        int res=f.fact(n);
        System.out.println("the factorial of "+n+" is "+res);
    }
    int fact(int n)
    {
        if (n == 0 || n == 1)
            return 1;
        return n *fact(n-1);
    }

}