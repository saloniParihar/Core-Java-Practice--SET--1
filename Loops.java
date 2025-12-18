//Print number 1 to N
/*public class Loops {
    public static void main(String args[])
    {
        for(int i = 1; i< 10; i++)
        {
            System.out.println(i);
        }
    } 
}*/
//-------------------------------------------
//Sum of Natural numbers
/*public class Loops{
    public static void main(String args[])
    {
        int sum = 0; 
        int n = 5;
        for(int i = 0; i <= n; i++)
        {
            sum = sum + i;
        }
        System.out.println(sum);
    }
}*/

//-----------------------------------------
//3.reverse the given number 
/*public class Loops{
    public static void main(String args[])
    {
        int n = 432;
        int rev = 0; 

        System.out.println("Original Number is = "+n);

        while(n!=0)
        {
            rev = (rev * 10) + n%10;
            n = n/10; 
        }
        System.out.println("Reverse Number is = "+rev);

    }
}*/
//------------------------------------------
//4.Palindrome Number
/*public class Loops{
    public static void main(String args[])
    {
        int n = 121;
        int orig = n;
        int rev = 0;

        while(n!=0)
        {
            rev = (rev*10)+n%10;
            n = n/10;
        }
        if(orig == rev)
        {
            System.out.println("Number Is Palindrome ");
        }
        else{
            System.out.println("Number is not Palindrome");
        }


    }
}*/
//-----------------------------------------------
//5. Factorial of  the number 
/*public class Loops{
    int fact(int n)
    {
        if(n == 0)
        {
            return 1;
        }
        else{
            return n*fact(n-1);
        }
    }
    public static void main(String args[])
    {
        Loops obj = new Loops();
         int r = obj.fact(5);
        System.out.println("The Factorial of a number is = "+r);
    }
}*/
//-------------------------------------------------
//6.Print Star Pattern 
/*public class Loops {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/
//-----------------------------------------------
//7.Number Pyramid Pattern
public class Loops {
    public static void main(String args[]) {
        int n = 5;

        for (int i = 1; i <= n; i++) 
             {
                //Print Spaces
            for ( int j = 1; j <= n-i; j++) 
                 {
                   System.out.print(" ");
                 }
                 //print spaces
               for (int k = 1; k <= 2*i-1; k++)
                   {
                     System.out.print("*");
                   }
                   // Move to the next line after each row
                  System.out.println();
        }

    }

}
