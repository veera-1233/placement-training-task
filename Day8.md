# Day 8

## Container With Most Water

Use two pointers at the ends of the height array. The area is the shorter height
multiplied by the distance between the pointers; move the pointer at the shorter
height inward. See `ContainerWithMostWater.java`.

## Minimum Ship Capacity

Find the minimum capacity that ships all packages in order within the given
number of days. Binary search between the heaviest package and the sum of all
package weights. See `ShipPackagesWithinDays.java`.

Example input:

```text
10 5
1 2 3 4 5 6 7 8 9 10
```

Output:

```text
15
```

## Java strings

A string is a sequence of characters represented by the `String` class in
`java.lang`. String literals use double quotes. Common methods include:

| Method | Purpose |
| --- | --- |
| `length()` | Get the number of characters |
| `toLowerCase()` / `toUpperCase()` | Change letter case |
| `trim()` | Remove leading and trailing whitespace |
| `concat(other)` | Join strings |
| `replace(old, replacement)` | Replace matching characters or text |
| `equals(other)` | Compare string contents |
| `charAt(index)` | Get the character at an index |
| `indexOf(value)` | Find the first matching index, or `-1` |
| `toCharArray()` | Convert the string to a character array |

Enhanced for loop syntax for visiting each array element:

```java
for (int value : values) {
    System.out.print(value + " ");
}
```

## Palindrome

Compare characters from the beginning and end, moving toward the center. See
`StringPalindrome.java`.

Example input and output:

```text
malayalam
palindrome
```

## Character counts

Count uppercase letters, lowercase letters, digits, spaces, and other characters
in the input line. See `CharacterTypeCount.java`.

Example input and output:

```text
Hi Hello World1234
3 9 4 2 0
```
