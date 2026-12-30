# Day 5: Array processing

Array processing means storing values in an array and accessing or updating
those values with looping statements.

## 1. Read and print an array

Read the number of terms, store each input value, and print the array in order.

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
```

Input:

```text
5
2 4 6 5 1
```

Output:

```text
2 4 6 5 1
```

## 2. Sum values whose last digit matches a lucky number

The remainder after dividing an integer by 10 is its last digit.

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of terms");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nenter lucky num");
        int lucky = sc.nextInt();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 10 == lucky) {
                sum += arr[i];
            }
        }
        System.out.println(sum);
    }
}
```

Example input:

```text
5
12 14 2 15 5
5
```

Output (including prompts):

```text
enter no of terms
12 14 2 15 5
enter lucky num
20
```

The matching values are `15` and `5`, so the sum is `20`.

## 3. Sum values that contain a lucky digit

Check each digit by repeatedly taking the remainder after division by 10. Add
an array value only once, even if the lucky digit appears more than once.

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of terms");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nenter lucky num");
        int lucky = sc.nextInt();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            int value = arr[i];
            while (value != 0) {
                int digit = value % 10;
                if (digit == lucky) {
                    sum += arr[i];
                    break;
                }
                value /= 10;
            }
        }
        System.out.println(sum);
    }
}
```

Example input:

```text
5
124 31 7 42 95
2
```

Output (including prompts):

```text
enter no of terms
124 31 7 42 95
enter lucky num
166
```

The values `124` and `42` contain the digit `2`, so their sum is `166`.

## 4. Find the minimum and maximum

Start with the first array value as both the minimum and maximum. Update each
when a smaller or larger value is found.

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of terms");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("\nMINIMUM:" + min);
        System.out.println("MAXIMUM:" + max);
    }
}
```

Example input:

```text
5
15 24 1 6 32
```

Output:

```text
enter no of terms
15 24 1 6 32
MINIMUM:1
MAXIMUM:32
```

## 5. Find the second-largest distinct value

Track the largest and second-largest distinct values while traversing the
array. If fewer than two distinct values are entered, there is no second
maximum.

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of terms");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = 0;
        int secondMax = 0;
        boolean hasMax = false;
        boolean hasSecondMax = false;

        for (int value : arr) {
            if (!hasMax || value > max) {
                if (hasMax) {
                    secondMax = max;
                    hasSecondMax = true;
                }
                max = value;
                hasMax = true;
            } else if (value < max && (!hasSecondMax || value > secondMax)) {
                secondMax = value;
                hasSecondMax = true;
            }
        }

        if (hasSecondMax) {
            System.out.println("second maximum:" + secondMax);
        } else {
            System.out.println("No second maximum");
        }
    }
}
```

Example input:

```text
5
10 4 10 8 2
```

Output:

```text
enter no of terms
second maximum:8
```
