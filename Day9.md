# Day 9: StringBuilder, anagrams, and pangrams

## Expanding a string

In this example, a number repeats the group of letters immediately before it.
For example, `abc3efg2` becomes `abcabcabcefgefg`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        StringBuilder result = new StringBuilder();
        int groupStart = 0;
        int i = 0;

        while (i < s.length()) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                i++;
                continue;
            }

            String group = s.substring(groupStart, i);
            int count = 0;
            while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                count = count * 10 + (s.charAt(i) - '0');
                i++;
            }
            for (int repeat = 0; repeat < count; repeat++) {
                result.append(group);
            }
            groupStart = i;
        }

        result.append(s.substring(groupStart));
        System.out.println(result);
        sc.close();
    }
}
```

## `StringBuilder`

`String` is immutable: an operation that appears to change a string creates a
new string. `StringBuilder` is mutable, so its contents can be changed without
creating a new object for each operation.

| Method | Purpose |
| --- | --- |
| `append(value)` | Add a value to the end |
| `insert(index, value)` | Insert a value at an index |
| `replace(start, end, value)` | Replace characters from `start` up to, but not including, `end` |
| `delete(start, end)` | Delete characters from `start` up to, but not including, `end` |
| `deleteCharAt(index)` | Delete the character at an index |
| `setCharAt(index, character)` | Replace the character at an index |
| `reverse()` | Reverse the contents |

## Anagram

Two strings are anagrams when one can be formed by rearranging the characters
of the other. For example, `listen` and `silent` are anagrams.

## Pangram

A pangram contains every letter of the English alphabet at least once. For
example, `The quick brown fox jumps over the lazy dog` is a pangram.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        boolean[] seen = new boolean[26];
        int lettersSeen = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z' && !seen[ch - 'a']) {
                seen[ch - 'a'] = true;
                lettersSeen++;
            }
        }

        System.out.println(lettersSeen == 26 ? "Pangram" : "Not Pangram");
        sc.close();
    }
}
```

## Lexicographically smallest palindromic arrangement

Given lowercase English letters, arrange all characters into a palindrome that
is lexicographically smallest. Such an arrangement is possible only when at
most one character has an odd frequency. Build the first half in alphabetical
order, place the odd-frequency character in the middle if there is one, then
append the reverse of the first half.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int[] frequency = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 'a' || ch > 'z') {
                System.out.println("Not possible");
                sc.close();
                return;
            }
            frequency[ch - 'a']++;
        }

        int oddCount = 0;
        int middleIndex = -1;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] % 2 != 0) {
                oddCount++;
                middleIndex = i;
            }
        }

        if (oddCount > 1) {
            System.out.println("Not possible");
            sc.close();
            return;
        }

        StringBuilder firstHalf = new StringBuilder();
        for (int i = 0; i < frequency.length; i++) {
            for (int count = 0; count < frequency[i] / 2; count++) {
                firstHalf.append((char) ('a' + i));
            }
        }

        StringBuilder palindrome = new StringBuilder(firstHalf);
        if (middleIndex != -1) {
            palindrome.append((char) ('a' + middleIndex));
        }
        palindrome.append(new StringBuilder(firstHalf).reverse());
        System.out.println(palindrome);
        sc.close();
    }
}
```
