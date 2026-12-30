# Day 3: Loops and number problems

## 1. `break`

`break` immediately exits the loop.

```java
class Main {
    public static void main(String[] args) {
        int i = 0;
        while (i < 6) {
            i++;
            if (i == 3) {
                break;
            }
            System.out.println(i);
        }
    }
}
```

Output:

```text
1
2
```

## 2. `continue`

`continue` skips the rest of the current iteration and proceeds to the next.

```java
class Main {
    public static void main(String[] args) {
        int i = 0;
        while (i < 6) {
            i++;
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }
    }
}
```

Output:

```text
1
2
4
5
6
```

## 3. Labeled `break`

A labeled `break` can exit an outer loop from inside a nested loop.

```java
class Main {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;

        outer:
        while (i < 6) {
            i++;
            while (j < 5) {
                j++;
                if (j == 3) {
                    break outer;
                }
                System.out.println(i);
            }
        }
    }
}
```

Output:

```text
1
1
```

## 4. Increasing daily savings

Ashwin deposits an initial amount on day one and increases the deposit by a
fixed increment each day. Print the total savings and the amount deposited on
the final day.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int increment = sc.nextInt();
        int days = sc.nextInt();
        int total = 0;
        int lastDayAmount = amount;

        for (int day = 1; day <= days; day++) {
            lastDayAmount = amount + (day - 1) * increment;
            total += lastDayAmount;
        }

        System.out.println("Total Savings: " + total);
        System.out.println("Last Day Savings: " + lastDayAmount);
    }
}
```

Input:

```text
100 20 5
```

Output:

```text
Total Savings: 700
Last Day Savings: 180
```

## 5. Ticket with the highest digit total

Find the number with the largest digit sum in an inclusive range. When digit
sums tie, keep the first (smallest) number.

```java
import java.util.Scanner;

class Main {
    static int digitSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        int winner = start;
        int maxSum = digitSum(start);

        for (int number = start + 1; number <= end; number++) {
            int sum = digitSum(number);
            if (sum > maxSum) {
                maxSum = sum;
                winner = number;
            }
        }

        System.out.println("Winning Ticket: " + winner);
        System.out.println("Digit Total: " + maxSum);
    }
}
```

Input:

```text
10 30
```

Output:

```text
Winning Ticket: 29
Digit Total: 11
```

## 6. Repeated digit-sum transformations

Repeatedly add the digits until one digit remains, and count the number of
transformations.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int transformations = 0;

        while (number > 9) {
            int sum = 0;
            int value = number;
            while (value > 0) {
                sum += value % 10;
                value /= 10;
            }
            number = sum;
            transformations++;
        }

        System.out.println("Final Value: " + number);
        System.out.println("Transformations: " + transformations);
    }
}
```

Input:

```text
9875
```

Output:

```text
Final Value: 2
Transformations: 3
```

## 7. Numerical identity card

Add the digits of a positive identification number. The card is accepted when
the original number is divisible by its digit total.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int value = number;
        int digitTotal = 0;

        while (value > 0) {
            digitTotal += value % 10;
            value /= 10;
        }

        System.out.println("Digit Total: " + digitTotal);
        if (number % digitTotal == 0) {
            System.out.println("Accepted");
        } else {
            System.out.println("Not accepted");
        }
    }
}
```

Input `18` produces:

```text
Digit Total: 9
Accepted
```

## 8. Royal Garden reconstruction

The fountain has radius `r`. The path extends from radius `r` to `r + w`, and
the grass fills the rest of the garden of radius `R`.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double gardenRadius = sc.nextDouble();
        double fountainRadius = sc.nextDouble();
        double pathWidth = sc.nextDouble();
        double tileCost = sc.nextDouble();
        double grassCost = sc.nextDouble();

        double pathArea = Math.PI
                * (Math.pow(fountainRadius + pathWidth, 2)
                - Math.pow(fountainRadius, 2));
        double grassArea = Math.PI
                * (Math.pow(gardenRadius, 2)
                - Math.pow(fountainRadius + pathWidth, 2));
        double totalCost = pathArea * tileCost + grassArea * grassCost;

        System.out.printf("Pathway Area: %.2f%n", pathArea);
        System.out.printf("Grass Area: %.2f%n", grassArea);
        System.out.printf("Total Cost: %.2f%n", totalCost);
    }
}
```

Input:

```text
20 5 3 100 50
```

Output:

```text
Pathway Area: 122.52
Grass Area: 1055.58
Total Cost: 65030.97
```

## 9. Hollow right triangle

Print stars along the left edge, the diagonal, and the bottom row.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i || i == rows) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
```

For input `5`:

```text
*
**
* *
*  *
*****
```

## 10. Number utilities menu

This menu demonstrates methods for reversing a number, checking an Adam
number, checking a prime number, and checking odd/even.

```java
import java.util.Scanner;

class Main {
    static int reverse(int number) {
        int reversed = 0;
        while (number != 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return reversed;
    }

    static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean isAdam(int number) {
        long square = (long) number * number;
        long reversed = reverse(number);
        long reversedSquare = reversed * reversed;
        return reverse((int) reversedSquare) == square;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Reverse Number");
        System.out.println("2. Adam Number");
        System.out.println("3. Prime Number");
        System.out.println("4. Odd or Even");
        int choice = sc.nextInt();
        int number = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Reversed Number = " + reverse(number));
                break;
            case 2:
                System.out.println(isAdam(number)
                        ? "Adam Number" : "Not an Adam Number");
                break;
            case 3:
                System.out.println(isPrime(number)
                        ? "Prime Number" : "Not a Prime Number");
                break;
            case 4:
                System.out.println(number % 2 == 0
                        ? "Even Number" : "Odd Number");
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}
```

## 11. Happy number

A happy number eventually reaches `1` when each value is replaced by the sum of
the squares of its digits. The unhappy sequence eventually reaches `4`, so
there is no need to store every earlier value.

```java
import java.util.Scanner;

class Main {
    static int sumOfDigitSquares(int number) {
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum += digit * digit;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        while (number != 1 && number != 4) {
            number = sumOfDigitSquares(number);
        }

        System.out.println(number == 1 ? "Happy number" : "Not Happy");
    }
}
```

## 12. Prime numbers in a range

```java
import java.util.Scanner;

class Main {
    static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();

        for (int number = start; number <= end; number++) {
            if (isPrime(number)) {
                System.out.print(number + " ");
            }
        }
    }
}
```
