# Personnel Records with a Binary Search Tree

A Java Swing app that stores employees in a hand-written binary search tree, ordered by employee number. It started as a data structures assignment.

![Screenshot](screenshot.png)

## Features

- Add an employee and find one by number
- In-order, pre-order, post-order and level-order listing
- Level-order traversal implemented with a queue

## Run

Requires JDK 8 or newer.

```bash
javac -d out src/*.java
java -cp out PersonnelApp
```

`PersonnelTree` holds the data structure and `PersonnelApp` holds the interface. The tree is not self-balancing, so adding numbers in sorted order makes it behave like a linked list. Records are kept in memory only.
