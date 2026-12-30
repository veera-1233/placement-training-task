# Day 12: Casting, abstraction, interfaces, and collections

## Reference type casting

Reference casting changes the type through which an object is accessed. It
does not change the object's actual class.

### Upcasting

Upcasting assigns a subclass object to a superclass reference. It is implicit
and safe: the reference can access the superclass members and overridden
methods, but not subclass-only members.

```java
class Shape {
    void draw() {
        System.out.println("Shape");
    }
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Rectangle");
    }

    void resize() {
        System.out.println("Resizing rectangle");
    }
}

Shape shape = new Rectangle(); // upcasting
shape.draw();                  // Rectangle (runtime dispatch)
```

### Downcasting

Downcasting assigns a superclass reference to a subclass reference. It
requires an explicit cast and is valid only when the referenced object really
is an instance of that subclass. Otherwise, Java throws
`ClassCastException`. Use `instanceof` when the object's type is uncertain.

```java
if (shape instanceof Rectangle) {
    Rectangle rectangle = (Rectangle) shape;
    rectangle.resize();
}
```

## Multiple inheritance

Java classes support single inheritance: one class can extend only one
superclass. This avoids ambiguity when unrelated base classes provide
conflicting implementations (sometimes called the diamond problem).

```text
    A     B
     \   /
       C
```

Java interfaces allow a class to implement multiple contracts:

```text
    A     B
     \   /
       C
```

## Abstraction and abstract classes

Abstraction exposes essential behavior while hiding implementation details.
An abstract method has no body and must be implemented by a concrete subclass.
An abstract class cannot be instantiated; it may contain fields, constructors,
concrete methods, and abstract methods.

```java
abstract class Polygon {
    abstract double area();
    abstract double perimeter();
}

class Rectangle extends Polygon {
    private final double side1;
    private final double side2;

    Rectangle(double side1, double side2) {
        this.side1 = side1;
        this.side2 = side2;
    }

    @Override
    double area() {
        return side1 * side2;
    }

    @Override
    double perimeter() {
        return 2 * (side1 + side2);
    }
}

class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5, 10);
        System.out.println("Area of Rectangle = " + rectangle.area());
        System.out.println("Perimeter of Rectangle = " + rectangle.perimeter());
    }
}
```

Output:

```text
Area of Rectangle = 50.0
Perimeter of Rectangle = 30.0
```

An abstract class can also contain concrete or static methods. If a class has
only abstract methods and no implementation, it is sometimes informally
called a pure abstract class; in Java, an interface is usually the better
construct for that role.

## Interfaces

An interface defines a contract that classes can implement. A class can
implement more than one interface. Interfaces can declare abstract, `default`,
and `static` methods; fields declared in an interface are implicitly
`public static final`.

An interface can extend one or more interfaces:

```java
interface A extends B {
    void run();
}
```

A class implements interfaces with `implements`:

```java
class D implements A, B, C {
    // Implement the required abstract methods.
}
```

### Implementing multiple interfaces

```java
interface Vehicle {
    void engineType(int choice);
}

interface ElectricVehicle {
    void powerCapacity(int capacity);
}

class Bike implements Vehicle, ElectricVehicle {
    @Override
    public void engineType(int choice) {
        if (choice == 1) {
            System.out.println("Petrol");
        } else if (choice == 2) {
            System.out.println("Diesel");
        }
    }

    @Override
    public void powerCapacity(int capacity) {
        System.out.println("Power Capacity is: " + capacity);
    }
}
```

The same object can be referenced through either interface:

```java
Bike bike = new Bike();
Vehicle vehicle = bike;
vehicle.engineType(2);

ElectricVehicle electricVehicle = bike;
electricVehicle.powerCapacity(10);
```

Output:

```text
Diesel
Power Capacity is: 10
```

## Collections

The Java Collections Framework provides interfaces and classes for groups of
objects. `Iterable` provides iteration support; `Collection` is a root
interface for collection types such as `List`, `Set`, and `Queue`. `Map` is
part of the framework but does not extend `Collection`.

### List

A `List` is ordered, allows duplicates, and supports index-based access.
Common implementations are `ArrayList`, `LinkedList`, and the legacy `Vector`.

```java
List<Integer> numbers = new ArrayList<>();
numbers.add(7);
numbers.add(5);
numbers.add(7);
numbers.remove(Integer.valueOf(5));
Collections.sort(numbers);
System.out.println(numbers); // [7, 7]
System.out.println(numbers.size()); // 2
numbers.clear();
```

Common operations include `add`, `remove`, `removeAll`, `clear`, `size`, and
sorting with `Collections.sort` or `List.sort`.

### Stack

`Stack` is a legacy class that extends `Vector`. For new code, `Deque` with
`ArrayDeque` is generally preferred for stack operations:

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(5);
stack.push(7);
System.out.println(stack.peek()); // 7
System.out.println(stack.pop());  // 7
System.out.println(stack.isEmpty()); // false
```

### Queue and priority queue

A queue typically processes elements in first-in, first-out order. A
`PriorityQueue` instead orders elements by priority; with natural ordering,
the head is the smallest element. It is typically implemented as a min-heap.
Use a comparator for a different priority order.

```java
Queue<Integer> queue = new ArrayDeque<>();
queue.add(5);
queue.add(7);
queue.add(9);
System.out.println(queue.remove()); // 5

Queue<Integer> priorities = new PriorityQueue<>();
priorities.add(7);
priorities.add(5);
priorities.add(9);
System.out.println(priorities.remove()); // 5
```
