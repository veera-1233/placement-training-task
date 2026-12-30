# Day 10: Constructors, static methods, and polymorphism

## Electricity bill example

A class can store an account number, customer name, and units used, then
calculate and display a bill. This example uses the same slab rates as the
classroom program:

- Up to 100 units: `50 + 2` per unit
- 101–200 units: `250 + 3` per unit above 100
- Above 200 units: `550 + 5` per unit above 200

```java
import java.util.Scanner;

class Sample {
    int no;
    int units;
    String name;

    void setDetails(int number, String customerName, int unitsUsed) {
        no = number;
        name = customerName;
        units = unitsUsed;
    }

    double calculateBill() {
        if (units > 200) {
            return 550 + (units - 200) * 5;
        } else if (units >= 101) {
            return 250 + (units - 100) * 3;
        }
        return 50 + units * 2;
    }

    void displayBill() {
        System.out.println(no + " " + name);
        System.out.printf("%.2f%n", calculateBill());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        String customerName = sc.next();
        int unitsUsed = sc.nextInt();

        Sample customer = new Sample();
        customer.setDetails(number, customerName, unitsUsed);
        customer.displayBill();
        sc.close();
    }
}
```

`calculateBill()` does not change `units`, so calling it more than once returns
the same bill.

## Constructors

A constructor initializes a new object. Its name is the same as the class name,
and it has no return type. It runs when an object is created with `new`.

```java
class Sample {
    int no;
    int units;
    String name;

    Sample(int number, String customerName, int unitsUsed) {
        no = number;
        name = customerName;
        units = unitsUsed;
    }
}
```

The object can now be initialized directly:

```java
Sample customer = new Sample(number, customerName, unitsUsed);
```

If a class declares no constructors, the compiler supplies a no-argument
default constructor. If the class declares a constructor (such as the
parameterized constructor above), the compiler does not also add a default
constructor. Add a no-argument constructor yourself if it is needed.

## `static` keyword

A static method belongs to the class, so it can be called using the class name
without first creating an object of that class:

```java
class BillPrinter {
    static void display(Sample customer) {
        customer.displayBill();
    }
}

// Call with an existing object:
BillPrinter.display(customer);
```

A static method can directly access static fields and call static methods. It
cannot directly use instance fields or instance methods because there is no
current object; it can access them through an object reference, as above. A
static method cannot use `this` or `super`.

## Polymorphism and overloading

Polymorphism means that an operation can take different forms. Method
**overloading** is compile-time polymorphism: methods have the same name but
different parameter lists. Constructor overloading follows the same principle.
A return type alone cannot distinguish overloaded methods.

This example overloads `calculateCost` for a square, rectangle, and circle.
Material rates are 5, 8, and 12 for material choices 1, 2, and 3 respectively.

```java
import java.util.Scanner;

class Sample {
    static double getMaterialRate(int material) {
        if (material == 1) {
            return 5;
        }
        if (material == 2) {
            return 8;
        }
        return 12;
    }

    double calculateCost(int side, int material) {
        return side * side * getMaterialRate(material);
    }

    double calculateCost(int length, int breadth, int material) {
        return length * breadth * getMaterialRate(material);
    }

    double calculateCost(double radius, int material) {
        return Math.PI * radius * radius * getMaterialRate(material);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        Sample calculator = new Sample();
        double total = 0;

        for (int i = 0; i < count; i++) {
            int choice = sc.nextInt();
            double cost;
            switch (choice) {
                case 1:
                    cost = calculator.calculateCost(sc.nextInt(), sc.nextInt());
                    break;
                case 2:
                    cost = calculator.calculateCost(
                            sc.nextInt(), sc.nextInt(), sc.nextInt());
                    break;
                case 3:
                    cost = calculator.calculateCost(
                            sc.nextDouble(), sc.nextInt());
                    break;
                default:
                    throw new IllegalArgumentException("Invalid shape choice: " + choice);
            }
            System.out.printf("%.2f%n", cost);
            total += cost;
        }

        System.out.printf("%.2f%n", total);
        sc.close();
    }
}
```

Example input and output:

```text
3
1 4 1
2 5 3 2
3 2.0 1
80.00
120.00
62.83
262.83
```

The two integer arguments select the square overload; three integer arguments
select the rectangle overload; a `double` radius selects the circle overload.
