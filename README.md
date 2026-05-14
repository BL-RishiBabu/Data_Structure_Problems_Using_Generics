# Data_Structure_Problems_Using_Generics

## Overview

This repository demonstrates a generic Java implementation of linked list operations for both unordered and ordered use cases. It covers the following use cases:

- UC 1: Create a simple linked list
- UC 2: Add nodes to the front (push)
- UC 3: Append nodes to the end
- UC 4: Insert a node in the middle
- UC 5: Delete the first node (pop)
- UC 6: Delete the last node (popLast)
- UC 7: Search for a node by value
- UC 8: Insert a node after a searched node
- UC 9: Calculate the size of the list
- UC 10: Maintain an ordered linked list using `Comparable`

## Generic LinkedList Infrastructure

A reusable generic linked list starts with a standard `Node<T>` class and a base `LinkedList<T>` class.

## UC 1 to UC 3: Creating and Appending

These use cases illustrate building the initial sequence `56 -> 30 -> 70`.

## UC 4 to UC 6: Insertion and Deletion

The next set of use cases demonstrates insertion into the middle and removal from the list ends.

## UC 7 to UC 9: Search, Insert, and Size

These operations support searching for a node, inserting after a found node, and counting the list size.

## UC 10: Ordered Linked List

An ordered linked list requires values to implement `Comparable<T>` so insertion keeps nodes sorted.

## Notes

- The generic implementation supports any data type for unordered operations.
- The ordered list uses `Comparable` so values are inserted in sorted order.
- This repository is intended as a learning example for generic linked list operations in Java.