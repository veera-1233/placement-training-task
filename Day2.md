# Day 2: Conditional statements

## 1. Multiples of 3 and 5

```java
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%3==0)
        {
            System.out.println("Hi");
        }
        if(n%5==0)
        {
            System.out.println("Hello");
        }

    }
}
```

## 2. Even or odd

```java
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if((n/2)*2==n)
        {
            System.out.println("even");
        }
        else
        {
            System.out.println("odd");
        }

    }
}
```

## 3. Divisibility and quotient parity

```java
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int d=sc.nextInt();
        int q=(n/d);
        if(n%d==0)
        {
            System.out.println("Divisible");
            System.out.println("Quotient:"+q);
            if(q%2==0)
            {
                System.out.println("even");

            }
            if(q%2==1)
            {
            System.out.println("odd");
            }


        }
        if(n%d==1)
        {
        System.out.println("not divisible");
    }}

}
```

## 4. Royal Trends shopping festival discount

A shopping mall named Royal Trends is organizing a grand shopping festival during the holiday season. Customers purchasing products worth less than ₹1,000 will not receive any discount. Customers spending between ₹1,000 and ₹4,999 will receive a 10% discount, while customers spending between ₹5,000 and ₹9,999 will receive a 20% discount. Customers whose purchases reach ₹10,000 or more will receive a 30% discount.

A cashier named Divya is responsible for calculating the final bills, but the increasing number of customers makes manual calculations difficult. She requests the development team to create an automated billing application.

Given the total purchase amount of a customer, write a Java program to calculate the discount amount and the final amount payable.

```java
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int d;
        int f;
        if(a<1000)
        {
            d=0;
            f=(a-d);
            System.out.println("discount"+d);
            System.out.println("Final amount"+f);

        }
        else if(a>=1000 && a<4999)
        {
            d=a*10/100;
            f=(a-d);
            System.out.println("discount"+d);
            System.out.println("Final amount"+f);
        }
        else if(a>5000 && a<9999)
        {
            d=a*20/100;
            f=(a-d);
            System.out.println("discount"+d);
            System.out.println("Final amount"+f);
        }
        else if(a>10000)
        {
            d=a*30/100;
            f=(a-d);
            System.out.println("discount"+d);
            System.out.println("Final amount"+f);
        }
        }

}
```

## 5. Switch fall-through

```java
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=2,sum=10;
        switch(n){
            case 1:
                sum+=5;
            case 2:
                sum+=9;
            case 3:
                sum+=8;
            default:
                sum=sum-5;
        }
        System.out.println(sum);
        }

}
```

## 6. Nested `while` and `do-while`

```java
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int i=1;
        while(i<8)
            {
                do{
                    i++;
                    if(i==3)
                        break;
                    System.out.println(i);
                }while(i<5);
            }
        }
}
```

## 7. Stable number

Dr. Vikram and his research assistants, Elena and Joshua, are developing an experimental machine that transforms numerical energy codes. Whenever a number is supplied to the machine, it separates the individual digits, calculates the square of each digit, and combines the results by adding them together. The newly generated value is then supplied back into the machine, and the same transformation continues repeatedly.

During their experiments, Elena discovers that certain energy codes eventually produce the value 1, while others repeatedly generate the same sequence of values without ever reaching 1. The research team considers a machine stable only when its energy code eventually reaches 1. Joshua is assigned to develop a program that determines whether a given energy code leads to a stable condition or becomes trapped in an endless cycle.

Help Joshua develop a Java program that displays `Stable` if the transformation eventually reaches 1; otherwise, display `Unstable`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        while (n != 1 && n != 4) {
            long sum = 0;
            while (n > 0) {
                long digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }
            n = sum;
        }

        if (n == 1) {
            System.out.println("Stable");
        } else {
            System.out.println("Unstable");
        }
    }
}
```

## 8. Incomplete code

The supplied snippet ends partway through a `for` loop:

```java
Scanner sc-new Scanner(System.in)
Int n=sc.nextInt();
Int count=0;
For(int i=1;i*i<=
```
