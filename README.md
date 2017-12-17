# Counting Sort in Java

Count occurrences in buckets indexed relative to the minimum value. Walk the buckets in order to write the sorted values back. Supply a positive bucket budget; a range exceeding that budget raises IllegalArgumentException before the array changes.

## Big O complexity

For n elements, the implementation uses O(n + r) time and O(r) auxiliary space, where r is the maximum minus the minimum plus one.

## Run

```sh
javac CountingSort.java
java CountingSort
```

Expected output

```text
[-2, 0, 4, 4, 5]
```
