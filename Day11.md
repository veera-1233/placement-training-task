# Day 11: Constructors and inheritance

## Constructor overloading

Constructor overloading means defining multiple constructors in the same class
with different parameter lists. Java selects the constructor whose parameters
match the arguments used when creating the object.

```java
import java.util.Scanner;

class Bank {
    int id;
    int exp;
    double weight;
    double value;

    Bank(int id, double weight) {
        this.id = id;
        this.weight = weight;
    }

    Bank(int id, double weight, int exp) {
        this(id, weight);
        this.exp = exp;
    }

    Bank(int id, double weight, int exp, double value) {
        this(id, weight, exp);
        this.value = value;
    }

    double calculate() {
        double result = weight * 40;
        if (exp == 1) {
            result += 100;
        }
        if (value != 0) {
            result += value * 2 / 100;
        }
        return result;
    }

    void print() {
        System.out.printf("%d %.2f%n", id, calculate());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                new Bank(sc.nextInt(), sc.nextDouble()).print();
                break;
            case 2:
                new Bank(sc.nextInt(), sc.nextDouble(), sc.nextInt()).print();
                break;
            case 3:
                new Bank(sc.nextInt(), sc.nextDouble(), sc.nextInt(),
                        sc.nextDouble()).print();
                break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}
```

Example input and output:

```text
3
104 5 1 10000
104 500.00
```

## Inheritance

Inheritance lets a subclass reuse and extend the fields and methods of a
superclass. The `extends` keyword declares class inheritance:

```java
class Subclass extends Superclass {
    // additional fields and methods
}
```

A Java class can extend only one class. Common class inheritance forms are
single, multilevel, and hierarchical. Java does not support multiple inheritance
of classes; similar combinations can be modeled with interfaces.

### Single inheritance

One subclass derives from one superclass:

```text
Circle  ->  Rect
```

```java
class Circle {
    int radius;

    void setRadius(int radius) {
        this.radius = radius;
    }

    void printArea() {
        System.out.println(3.14 * radius * radius);
    }
}

class Rect extends Circle {
    int length;
    int breadth;

    void setDimensions(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void printArea() {
        super.printArea();
        System.out.println(length * breadth);
    }
}
```

### `super` and method overriding

When a subclass constructor needs to initialize its superclass, call
`super(arguments)` as its first statement. The `super` keyword can also call a
superclass method. A subclass overrides an inherited method by providing a
method with the same signature; `@Override` helps the compiler verify this.

```java
class Circle {
    int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    void print() {
        System.out.println(3.14 * radius * radius);
    }
}

class Rect extends Circle {
    int length;
    int breadth;

    Rect(int radius, int length, int breadth) {
        super(radius);
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void print() {
        super.print();
        System.out.println(length * breadth);
    }
}
```

### Multilevel and hierarchical inheritance

In multilevel inheritance, a class derives from another derived class:

```text
A  ->  B  ->  C
```

In hierarchical inheritance, multiple subclasses derive from the same
superclass:

```text
      A
     / \
    B   C
```

### Inheritance example: transport employee salary

```java
class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }

    void displayEmployee() {
        System.out.println(employeeId + " " + employeeName);
    }
}

class TransportEmployee extends Employee {
    int distance;

    TransportEmployee(int id, String name, double salary, int distance) {
        super(id, name, salary);
        this.distance = distance;
    }

    double calculateAllowance() {
        if (distance <= 10) {
            return basicSalary * 0.05;
        } else if (distance <= 30) {
            return basicSalary * 0.10;
        }
        return basicSalary * 0.15;
    }

    double calculateFinalSalary() {
        return basicSalary + calculateAllowance();
    }

    void displaySalaryDetails() {
        displayEmployee();
        System.out.printf("%.2f%n", calculateAllowance());
        System.out.printf("%.2f%n", calculateFinalSalary());
    }
}
```

For an employee with salary `20000` and commute distance `8`, the allowance is
`1000.00` and the final salary is `21000.00`.

### Multilevel inheritance example: student certification

```java
class Student {
    int registerNumber;
    String studentName;

    Student(int number, String name) {
        registerNumber = number;
        studentName = name;
    }

    void displayStudent() {
        System.out.println(registerNumber + " " + studentName);
    }
}

class AcademicRecord extends Student {
    int mark1;
    int mark2;
    int mark3;

    AcademicRecord(int number, String name, int mark1, int mark2, int mark3) {
        super(number, name);
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }
}

class Certification extends AcademicRecord {
    Certification(int number, String name, int mark1, int mark2, int mark3) {
        super(number, name, mark1, mark2, mark3);
    }

    String determineCertificate() {
        double average = calculateAverage();
        if (average < 40) {
            return "Not Qualified";
        } else if (average < 50) {
            return "Qualified";
        } else if (average < 70) {
            return "Bronze";
        } else if (average < 85) {
            return "Silver";
        }
        return "Gold";
    }

    void displayResult() {
        displayStudent();
        System.out.println(calculateTotal());
        System.out.println(calculateAverage());
        System.out.println(determineCertificate());
    }
}
```

For marks `90`, `90`, and `99`, the total is `279`, the average is `93.0`, and
the certificate is `Gold`.

## `final`, `finally`, and `finalize`

- A `final` variable can be assigned only once. It is often used for constants.
- A `final` method cannot be overridden by a subclass.
- A `final` class cannot be extended.
- A `finally` block is part of exception handling and normally runs when control
  leaves the associated `try`/`catch` block, whether or not an exception occurs.
- `finalize()` is unrelated to the `finally` block. Finalization is deprecated
  and unreliable; it is not a way to explicitly deallocate memory. Prefer
  try-with-resources for resources that need cleanup.

## Overloading and overriding

| Overloading | Overriding |
| --- | --- |
| Same method name with different parameter lists, usually in one class | Subclass provides an implementation with the same signature as an inherited method |
| Resolved at compile time | Resolved at runtime for instance methods |
| Return type alone cannot distinguish overloads | The override must use a compatible return type |
| Does not require inheritance | Requires inheritance |
