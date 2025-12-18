import java.util.Scanner;

//1.Method to add to numbers
/*public class methodsFile {
    static int AddNum(int num1, int num2) {
        int sum = num1 + num2;
        return sum;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to sum:");
        System.out.println("Enter First Number:");
        int num1 = sc.nextInt();
        System.out.println("Enter Second Number:");
        int num2 = sc.nextInt();

        int result = AddNum(num1, num2);
        System.out.println("The Sum of the numbers = " + result);

    }
}*/
//-----------------------------------------------------------------------
//-----------------------------------------------------------------------
//2.Method to check Prime
public class methodsFile{
    static boolean isPrime(int n)
    {
        if(n<=1)
            return false;
        for(int i = 2; i <= n/2;i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String args[])
    {
         int n= 7;
        
        if(isPrime(n))
        {
            System.out.println("Number is Prime");
        }
        else{
            System.out.println("Number is not Prime");
        }
    }
}
//-----------------------------------------
//-------------------------------------------
//3. Pass Array to method
/*public class methodsFile{
    static void PrintArray(int arr[],int n)
    {
        for(int i = 0; i< n; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String args[])
    {
        int arr[] = { 10, 20, 30, 40};
        int n = arr.length;
        PrintArray(arr, n);
    }
}*/
//--------------------------------------
//----------------------------------------
//4.Method Overloading
/*public class methodsFile {
    static int Add(int a, int b) {
        return a + b;
    }

    static int Add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String args[]) {
        System.out.println(Add(2, 3));
        System.out.println(Add(5, 5, 5));

    }
}*/
//----------------------------------------------------
//5. Recursive function to print Fibonacci Series
/*public class methodsFile{
    static int fibonacci(int n)
    {
        if(n == 0)
            return 0;
        if(n == 1)
            return 1;
        return fibonacci(n-1) + fibonacci(n-2);
    }
    public static void main(String args[])
    {
        int n = 8;
        int result = fibonacci(n);

        for(int i = 1; i<= n; i++)
        {
        System.out.println(fibonacci(i) + " ");
        }

    }
}*/
//----------------------------------------------------
//6.Recursive funtion to print Factorial number
/*public class methodsFile{
    static int fact(int n)
    {
        if(n==0)
        {
            return 1;
        }
        else{
        return n*fact(n-1);
        }
    }
    public static void main(String args[])
    {
        int result = fact(5);
        System.out.println("The Factorial of this number is:"+result);
    }
}*/