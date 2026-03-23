# Artifact Chain: Linked Structures (JavaBasics_Task_270_V0.1)

## 📖 Description
In low-level programming and algorithm design, linked structures are essential for dynamic data management. This project demonstrates how to build a simple **Linked List** using a **Static Nested Class** (`Link`). By making the `Link` class static and private, we encapsulate the internal mechanics of the chain, ensuring that the outside world only interacts with the `ArtifactChain` while the nodes themselves remain lightweight and independent of the parent object's instance state.

## 📋 Requirements Compliance
- **Private Static Nested Class**: Encapsulated the `Link` structure to prevent external access.
- **Dynamic Insertion**: Implemented `addArtifact` to insert new elements at the head of the chain.
- **Traversal Logic**: Created `displayChain` to iterate through the linked nodes until reaching the end (null).
- **Memory Efficiency**: Used a static nested class to avoid the overhead of an implicit outer class reference in every node.

## 🚀 Architectural Stack
- Java 8+ (Static Nested Classes, Object Referencing, Linked Structures)

## 🏗️ Implementation Details
- **ArtifactChain**: The manager class controlling the head of the sequence.
- **Link**: The private static data carrier holding a value and a pointer to the next link.
- **ArtifactApp**: The entry point for building and displaying the magical chain.

## 📋 Expected result
```text
Artifact's value: 15
Artifact's value: 10
Artifact's value: 5
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_270/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── ArtifactChain.java
    │                  └── ArtifactApp.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class ArtifactApp {

    public static void main(String[] args) {

        ArtifactChain chain = new ArtifactChain();

        chain.addArtifact(5);
        chain.addArtifact(10);
        chain.addArtifact(15);

        chain.displayChain();
    }
}
```
```java
package com.yurii.pavlenko;

public class ArtifactChain {

    private Link head;

    private static class Link {
        private int value;
        private Link next;

        public Link(int value) {
            this.value = value;
        }
    }

    public void addArtifact(int artifactValue) {
        Link newLink = new Link(artifactValue);
        newLink.next = head;
        head = newLink;
    }

    public void displayChain() {
        Link current = head;
        while (current != null) {
            System.out.println("Artifact's value: " + current.value);
            current = current.next;
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
