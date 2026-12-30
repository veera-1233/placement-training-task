# Day 13: Collections and exception handling

## Collections

### Deque

A double-ended queue (`Deque`) supports insertion and removal at both its
front and its end. Java's `Deque` is an interface; `ArrayDeque` is a common
implementation.

```java
Deque<Integer> numbers = new ArrayDeque<>();
numbers.addFirst(10);
numbers.addLast(20);
System.out.println(numbers.removeFirst());
System.out.println(numbers.removeLast());
```

### Set

A `Set` stores unique elements; adding a duplicate does not create another
entry. The main implementations differ in iteration order:

| Implementation | Behavior |
| --- | --- |
| `HashSet` | Does not guarantee an iteration order |
| `LinkedHashSet` | Maintains insertion order |
| `TreeSet` | Sorts elements by their natural order or a supplied comparator |

```java
Set<Integer> numbers = new TreeSet<>();
numbers.add(30);
numbers.add(10);
numbers.add(30);
System.out.println(numbers); // [10, 30]
```

### Map

A `Map` stores key-value pairs. Keys are unique; putting a value for an
existing key replaces its previous value.

| Implementation | Behavior |
| --- | --- |
| `HashMap` | Does not guarantee an iteration order |
| `LinkedHashMap` | Maintains insertion order by default; it can also be configured for access order |
| `TreeMap` | Sorts entries by key |
| `Hashtable` | Legacy synchronized map; does not allow null keys or values |

```java
Map<String, Integer> scores = new HashMap<>();
scores.put("Ravi", 90);
scores.put("Mina", 95);
System.out.println(scores.get("Mina")); // 95
```

## Exception handling

Java distinguishes exceptions from errors. An `Exception` represents a
condition an application may handle. An `Error` generally represents a serious
problem that applications are not expected to recover from. Syntax errors are
reported by the compiler, while a logical error is a bug that makes a program
produce an incorrect result.

### Checked and unchecked exceptions

Checked exceptions are checked by the compiler. A method must catch one or
declare it with `throws`. They are subclasses of `Exception` that are not
subclasses of `RuntimeException`.

Examples include:

- `IOException`, including `FileNotFoundException`
- `SQLException`
- `ClassNotFoundException`
- `InterruptedException`

Unchecked exceptions are subclasses of `RuntimeException`. A method is not
required to catch or declare them.

Examples include:

- `NullPointerException`
- `ArithmeticException`
- `ArrayIndexOutOfBoundsException`
- `IllegalArgumentException`, including `NumberFormatException`
- `ClassCastException`

### `try`, `catch`, and `finally`

- A `try` block contains code that may throw an exception.
- A `catch` block handles a matching exception. If no exception is thrown,
  that block is skipped. When several `catch` blocks are used, place more
  specific exception types before more general ones.
- A `finally` block is optional and normally runs as control leaves the
  `try`/`catch`, whether an exception occurred or not. It is commonly used for
  cleanup; try-with-resources is preferred for closing resources.

```java
import java.util.InputMismatchException;
import java.util.Scanner;

class Sample {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("division by zero not possible");
        } catch (InputMismatchException e) {
            System.out.println("input exception");
        }
    }
}
```

For input `a`, the program prints:

```text
input exception
```

### User-defined exceptions

Create a checked exception by extending `Exception` (or an unchecked exception
by extending `RuntimeException`). Pass a useful message to the superclass
constructor:

```java
class AddException extends Exception {
    AddException(String message) {
        super(message);
    }
}

class Sample {
    static void validateMark(int mark) throws AddException {
        if (mark < 0 || mark > 100) {
            throw new AddException("invalid mark");
        }
    }

    public static void main(String[] args) {
        try {
            validateMark(-5);
        } catch (AddException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Output:

```text
invalid mark
```

### Production validation example

Each cycle is checked in temperature, pressure, and voltage order. The first
invalid measurement in a cycle is reported, so that cycle contributes one
failure.

```java
import java.util.Scanner;

class Main {
    static int successCount;
    static int failureCount;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int cycles = sc.nextInt();
            for (int i = 0; i < cycles; i++) {
                int temperature = sc.nextInt();
                int pressure = sc.nextInt();
                int voltage = sc.nextInt();
                System.out.println("Cycle closed");

                try {
                    if (temperature > 100) {
                        throw new TempValid();
                    }
                    if (pressure > 200) {
                        throw new PressValid();
                    }
                    if (voltage < 180 || voltage > 250) {
                        throw new VoltValid();
                    }
                    successCount++;
                    System.out.println("Production successful");
                } catch (TempValid e) {
                    failureCount++;
                    System.out.println(e.getMessage());
                } catch (PressValid e) {
                    failureCount++;
                    System.out.println(e.getMessage());
                } catch (VoltValid e) {
                    failureCount++;
                    System.out.println(e.getMessage());
                }
            }
        }

        System.out.println(successCount + " " + failureCount + " "
                + successCount * 50);
    }
}

class TempValid extends Exception {
    TempValid() {
        super("Temperature alert");
    }
}

class PressValid extends Exception {
    PressValid() {
        super("Pressure alert");
    }
}

class VoltValid extends Exception {
    VoltValid() {
        super("Voltage alert");
    }
}
```

Example input:

```text
3
80 150 220
90 180 200
100 200 250
```

Output:

```text
Cycle closed
Production successful
Cycle closed
Production successful
Cycle closed
Production successful
3 0 150
```
