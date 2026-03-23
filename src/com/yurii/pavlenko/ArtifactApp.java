package com.yurii.pavlenko;

/**
 * Entry point to simulate the creation of an artifact chain.
 */
public class ArtifactApp {

    public static void main(String[] args) {
        // Initialize the chain manager
        ArtifactChain chain = new ArtifactChain();

        // Add artifacts (last added becomes the first in the output)
        chain.addArtifact(5);
        chain.addArtifact(10);
        chain.addArtifact(15);

        // Display the complete sequence
        chain.displayChain();
    }
}