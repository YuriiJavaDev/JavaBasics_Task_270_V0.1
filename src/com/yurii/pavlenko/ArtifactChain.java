package com.yurii.pavlenko;

/**
 * Manages a chain of linked magical artifacts.
 */
public class ArtifactChain {
    // Reference to the start of the chain
    private Link head;

    /**
     * Private static nested class representing a single link in the chain.
     * It is static because it only needs its own data and a reference to another Link.
     */
    private static class Link {
        private int value;
        private Link next;

        public Link(int value) {
            this.value = value;
        }
    }

    /**
     * Adds a new artifact to the beginning of the chain.
     */
    public void addArtifact(int artifactValue) {
        Link newLink = new Link(artifactValue);
        // Point the new link to the current head
        newLink.next = head;
        // Make the new link the new head of the chain
        head = newLink;
    }

    /**
     * Traverses the chain and prints each artifact's value.
     */
    public void displayChain() {
        Link current = head;
        while (current != null) {
            System.out.println("Artifact's value: " + current.value);
            current = current.next;
        }
    }
}