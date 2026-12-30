# Day 4: Patterns, number checks, and recursion

## 1. Concentric number pattern

For each cell, print its distance from the nearest edge plus one.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                int distance = Math.min(
                        Math.min(row, size - row - 1),
                        Math.min(column, size - column - 1));
                System.out.print((distance + 1) + " ");
            }
            System.out.println();
        }
    }
}
```

For input `6`:

```text
1 1 1 1 1 1
1 2 2 2 2 1
1 2 3 3 2 1
1 2 3 3 2 1
1 2 2 2 2 1
1 1 1 1 1 1
```

## 2. Spiral number pattern

The outer layer is filled clockwise, then the same process is applied to each
inner layer.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                int layer = Math.min(
                        Math.min(row, column),
                        Math.min(size - row - 1, size - column - 1));
                int width = size - 2 * layer;
                int first = size * size - width * width + 1;
                int value;

                if (row == layer) {
                    value = first + column - layer;
                } else if (column == size - layer - 1) {
                    value = first + width - 1 + row - layer;
                } else if (row == size - layer - 1) {
                    value = first + 3 * (width - 1) - (column - layer);
                } else {
                    value = first + 4 * (width - 1) - (row - layer);
                }
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
```

For input `6`:

```text
1 2 3 4 5 6
20 21 22 23 24 7
19 32 33 34 25 8
18 31 36 35 26 9
17 30 29 28 27 10
16 15 14 13 12 11
```

## 3. Reverse an integer

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int reversed = 0;

        while (number != 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }

        System.out.println(reversed);
    }
}
```

Input `-1012` produces `-2101`.

## 4. Prime number

A prime number is greater than one and has no divisors other than one and
itself.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        boolean prime = number >= 2;

        for (int divisor = 2; prime && divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                prime = false;
            }
        }

        System.out.println(prime ? "prime number" : "not prime number");
    }
}
```

## 5. Adam number

A number is an Adam number when the reverse of the square of its reverse is
equal to its own square.

```java
import java.util.Scanner;

class Main {
    static long reverse(long number) {
        long reversed = 0;
        while (number != 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long number = sc.nextLong();
        long square = number * number;
        long reversed = reverse(number);
        long reversedSquare = reversed * reversed;

        if (reverse(reversedSquare) == square) {
            System.out.println("Adam number");
        } else {
            System.out.println("Not Adam number");
        }
    }
}
```

Input `12` produces `Adam number`.

## 6. Factorial by recursion

The factorial of `n` is `n * (n - 1) * ... * 1`. The base cases stop the
recursive calls.

```java
import java.util.Scanner;

class Main {
    static long factorial(int number) {
        if (number == 0 || number == 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(factorial(number));
    }
}
```

Input `5` produces `120`.

## 7. Sum and product of digits by recursion

This recursive method checks whether the sum of a number's digits equals their
product.

```java
import java.util.Scanner;

class Main {
    static boolean hasEqualDigitSumAndProduct(int number, int sum, int product) {
        if (number == 0) {
            return sum == product;
        }
        int digit = number % 10;
        return hasEqualDigitSumAndProduct(
                number / 10, sum + digit, product * digit);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        boolean accepted = hasEqualDigitSumAndProduct(number, 0, 1);
        System.out.println(accepted ? "Accepted" : "Rejected");
    }
}
```

Input `213` produces `Accepted`.

## 8. Reverse a number by recursion

```java
import java.util.Scanner;

class Main {
    static int reverse(int number, int reversed) {
        if (number == 0) {
            return reversed;
        }
        return reverse(number / 10, reversed * 10 + number % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(reverse(number, 0));
    }
}
```

## 9. Fibonacci sequence by recursion

```java
import java.util.Scanner;

class Main {
    static int fibonacci(int number) {
        if (number == 0) {
            return 0;
        }
        if (number == 1) {
            return 1;
        }
        return fibonacci(number - 1) + fibonacci(number - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int terms = sc.nextInt();
        for (int i = 0; i < terms; i++) {
            System.out.println(fibonacci(i));
        }
    }
}
```

For input `5`:

```text
0
1
1
2
3
```

## 10. Armstrong number

An Armstrong number is equal to the sum of each digit raised to the number of
digits in the original number.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int original = number;
        int digits = String.valueOf(number).length();
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += (int) Math.pow(digit, digits);
            number /= 10;
        }

        if (sum == original) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is not an Armstrong number");
        }
    }
}
```

Input `153` produces `153 is an Armstrong number`.

## 11. Palindrome number by recursion

```java
import java.util.Scanner;

class Main {
    static int reverse(int number, int reversed) {
        if (number == 0) {
            return reversed;
        }
        return reverse(number / 10, reversed * 10 + number % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (number == reverse(number, 0)) {
            System.out.println(number + " is a Palindrome number");
        } else {
            System.out.println(number + " is not a Palindrome number");
        }
    }
}
```

Input `121` produces `121 is a Palindrome number`.

## 12. Count lamps using recursion

If row `n` contains `n` lamps, the total number of lamps in `n` rows is the
sum from one through `n`.

```java
import java.util.Scanner;

class Main {
    static int countLamps(int rows) {
        if (rows == 0) {
            return 0;
        }
        return rows + countLamps(rows - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        System.out.println(countLamps(rows));
    }
}
```

Input `5` produces `15`.

## 13. Count arrangements using factorial

The number of arrangements of `n` distinct objects is `n!`.

```java
import java.util.Scanner;

class Main {
    static long countArrangements(int number) {
        if (number == 0 || number == 1) {
            return 1;
        }
        return number * countArrangements(number - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(countArrangements(number));
    }
}
```

Input `5` produces `120`.
