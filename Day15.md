# Day 15: Binary search and sorting

## Binary search

Binary search works on a sorted array. Keep a search interval with `left` and
`right` indices, compare the middle element with the key, then discard the half
that cannot contain the key. The iterative implementation takes `O(log N)` time
and `O(1)` auxiliary space. See `BinarySearch.java`.

## Search insert position

For a sorted array of distinct values, the lower bound is the first index whose
value is greater than or equal to the key. This is also the insertion position
when the key is absent. The array is not modified. See
`SearchInsertPosition.java` (`O(log N)` time, `O(1)` auxiliary space).

## Recursive binary search

Binary search can also be implemented recursively by passing the remaining
interval to each call. See `RecursiveBinarySearch.java`.

## First and last occurrence

For a sorted array that can contain duplicates, perform two binary searches:
one for the first index whose value is at least the key, and one for the first
index whose value is greater than the key. From these bounds, calculate the
last index and occurrence count. This avoids a linear scan. See
`SearchRange.java` (`O(log N)` time, `O(1)` auxiliary space).

## Sorting

Sorting arranges array elements in ascending or descending order. These
examples sort in ascending order:

- `BubbleSort.java` swaps adjacent out-of-order values. It is stable and has
  `O(N^2)` worst-case time and `O(1)` auxiliary space.
- `SelectionSort.java` repeatedly selects the smallest remaining value. It has
  `O(N^2)` time and `O(1)` auxiliary space.
- `InsertionSort.java` inserts each value into the already sorted prefix. It is
  stable and has `O(N^2)` worst-case time and `O(1)` auxiliary space.

The quadratic sorting algorithms are intended for learning and small inputs.
