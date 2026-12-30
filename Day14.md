# Day 14: Wrapper classes, packages, access modifiers, and streams

## Wrapper classes

Wrapper classes represent primitive values as objects and provide methods for
converting between primitive values, wrapper objects, and strings. They are in
`java.lang`, which is imported automatically.

| Primitive | Wrapper |
| --- | --- |
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

### Primitive and wrapper conversions

Java supports autoboxing and unboxing. `valueOf` is also available for explicit
conversion to a wrapper object:

```java
int number = 5;
Integer boxed = Integer.valueOf(number);
int unboxed = boxed.intValue();

System.out.println(boxed + " " + unboxed);
```

Output:

```text
5 5
```

### Primitive values and strings

Use `toString` to convert a primitive value to a `String`. Use `parseInt` to
convert a numeric string to the primitive `int` type, or `valueOf` to convert it
to an `Integer` object:

```java
int number = 100;
String text = Integer.toString(number);
int parsed = Integer.parseInt("123");
Integer wrapped = Integer.valueOf("123");

System.out.println(text);
System.out.println(text.getClass().getSimpleName());
System.out.println(parsed);
System.out.println(wrapped);
```

Output:

```text
100
String
123
123
```

`parseInt` and `valueOf` throw `NumberFormatException` if the input is not a
valid integer string.

### Sum command-line arguments

Arguments passed to `main` are strings. Parse each argument once before adding
it to the sum:

```java
class Main {
    public static void main(String[] args) {
        int sum = 0;
        for (String arg : args) {
            sum += Integer.parseInt(arg);
        }
        System.out.println(sum);
    }
}
```

For example, running `java Main 10 20 30` prints `60`.

## Packages

A package groups related classes and interfaces. Java has built-in packages and
user-defined packages.

Some commonly used packages are:

- `java.lang`: language essentials such as `String`, `Integer`, and `Math`.
  This package is imported automatically.
- `java.io`: input/output APIs such as `FileInputStream` and `DataInputStream`.
- `java.util`: utility APIs such as collections and `Scanner`.
- `java.net`: networking APIs such as `Socket` and `ServerSocket`.
- `java.awt`: Abstract Window Toolkit (AWT) user-interface APIs.
- `java.sql`: database access APIs, including `Connection` and `Statement`.

The Applet API is deprecated and has been removed from recent Java releases;
it should not be used for new applications.

### Creating and using a user-defined package

The package declaration must be the first non-comment line in a source file.
For a class named `college.Student`, store `Student.java` in a `college`
directory:

```java
package college;

public class Student {
    private final int rollNumber;
    private final String name;
    private final double average;

    public Student(int rollNumber, String name, double average) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.average = average;
    }

    public void print() {
        System.out.println("Student Rollno: " + rollNumber);
        System.out.println("Student Name: " + name);
        System.out.println("Student Average: " + average);
    }
}
```

Another class can import and use it:

```java
import college.Student;

class Main {
    public static void main(String[] args) {
        Student student = new Student(101, "Sabari", 95.5);
        student.print();
    }
}
```

## Access modifiers

Access modifiers control where classes, fields, constructors, and methods can
be accessed. “Friendly” is an older informal term for package-private access;
there is no `friendly` keyword in Java. Package-private access is written by
omitting a modifier.

| Modifier | Same class | Same package | Subclass in another package | Other package, not a subclass |
| --- | --- | --- | --- | --- |
| `public` | Yes | Yes | Yes | Yes |
| `protected` | Yes | Yes | Yes, through inheritance | No |
| package-private (no modifier) | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

Top-level classes can be `public` or package-private; `protected` and `private`
apply to nested classes, not top-level classes.

## Streams

A stream is a flow of data between a source and a destination. Input streams
read data into a program; output streams write data from a program.

### Byte streams

Byte streams handle raw 8-bit data and are commonly used for binary files.
Examples include:

- `InputStream` and `OutputStream` (base classes)
- `FileInputStream` and `FileOutputStream`
- `BufferedInputStream` and `BufferedOutputStream`
- `DataInputStream` and `DataOutputStream`

### Character streams

Character streams handle text and character encoding. Examples include:

- `Reader` and `Writer` (base classes)
- `FileReader` and `FileWriter`
- `BufferedReader` and `BufferedWriter`
- `InputStreamReader` and `OutputStreamWriter`

`InputStreamReader` and `OutputStreamWriter` bridge byte streams and character
streams, converting between bytes and characters using a charset.
