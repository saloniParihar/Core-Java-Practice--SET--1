import java.util.Scanner;
//1.Largest of three numbers:
//---------------------------
public class Basics {

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Number:");
        int num1 = sc.nextInt();
        System.out.println("Enter the Second Number:");
        int num2 = sc.nextInt();
        System.out.println("Enter the Third Number:");
        int num3 = sc.nextInt();

        if(num1 > num2 && num1 > num3)
        {
            System.out.println("Num1 is is greater ="+num1);
        }
        else if(num2 > num1 && num2 > num3)
        {
            System.out.println("Num2 is greater = "+num2);
        }
        else{
            System.out.println("Num3 is greater = "+num3);
        }
    }
    
}
//---------------------------------------
//2.Check Even or Odd
/*public class Basics{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to check Even Or Odd:");
        
        int num = sc.nextInt();

        if(num % 2 == 0)
        {
            System.out.println("Given number is Even = " +num);
        }
        else{
            System.out.println("Given number is Odd = "+num);
        }
    }
}*/
//----------------------------------------
//3.Swap two Numbers without using third Variable
/*public class Basics{
    public static void main(String args[])
    {
        int a = 5;//0101
        int b = 3;//0011

        System.out.println("Numbers before Swapping :" +a +" and "+ b);

        a = a^b;
        b = a^b;
        a = a^b;

        System.out.println("Numbers after Swapping :"+a+ " and " + b); 

    }
}*/
//--------------------------------------------
//4.Print Fibonacci Series
/*public class Basics{
    public static void main(String args[])
    {
        int a = 0; 
        int b = 1;

        int n= 8;
        for(int i = 1; i<=n; i++)
        {
            System.out.println(a+ " ");
            int c= a+b;
            a= b;
            b= c;
        }
    }
}*/
//----------------------------------------------
/*public class Basics{
    public static void main(String args[])
    {
        int a= 10; 
        int b= 5;

        char op = 0;
        switch(op)
        {
            case '+':System.out.println(a+b);
            break;
            case '-':System.out.println(a-b);
            break;
            case '*':System.out.println(a*b);
            break;
            case '/':System.out.println(a/b);
            break;
            default:
                System.out.println("Invalid Please Enter any Operation");      
        }
    }
}*/

