import  java.util.Scanner;
class AddComplex{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number1 real part:");
        int a1=sc.nextInt();
        System.out.println("Enter number1 imaginary part:");
        int b1=sc.nextInt();
        System.out.println("Enter number2 real part:");
        int a2=sc.nextInt();
        System.out.println("Enter number2 imaginary part:");
        int b2=sc.nextInt();

        int a3=a1+a2;
        int b3=b1+b2;

        System.out.println("sum is :"+a3+"+i"+b3);

    }
}