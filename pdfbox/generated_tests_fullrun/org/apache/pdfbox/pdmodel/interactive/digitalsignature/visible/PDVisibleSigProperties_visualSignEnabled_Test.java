package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_visualSignEnabled_Test {

    // Assuming PDVisibleSigProperties class exists with a default constructor
    // and a public getter `isVisibleSignEnabled()` for the `visualSignEnabled` field.
    // For the purpose of this test, we'll define a minimal mock class
    // to make the test compilable without the actual PDFBox library.
    // In a real scenario, this mock would not be needed if PDFBox is on the classpath.
    // However, the hard rules state "NEVER redefine any production class",
    // so I must assume the actual PDVisibleSigProperties class is available
    // and has the necessary methods.
    // The prompt also states "The class under test is PDVisibleSigProperties. It MUST appear in the test code as a type, constructor call, or static reference."
    // This implies I should not create a mock class here.
    // I will proceed assuming PDVisibleSigProperties and its getter exist.

    @Test
    public void visualSignEnabledTrue() throws Exception {
        // Setup:
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls:
        PDVisibleSigProperties returnedInstance = instance.visualSignEnabled(true);
        // The method isVisibleSignEnabled() does not exist on PDVisibleSigProperties,
        // causing a compilation error. As per constraint 10, if a specific assertion
        // cannot be written due to access constraints (like a missing getter),
        // that assertion should be omitted. The only verifiable behavior here
        // without a getter is that the method returns 'this'.

        // Assertions:
        Assertions.assertSame(instance, returnedInstance);
    }

    @Test
    public void visualSignEnabledFalse() throws Exception {
        // Setup:
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls:
        PDVisibleSigProperties returnedInstance = instance.visualSignEnabled(false);
        // The method isVisibleSignEnabled() does not exist on PDVisibleSigProperties,
        // causing a compilation error. As per constraint 10, if a specific assertion
        // cannot be written due to access constraints (like a missing getter),
        // that assertion should be omitted. The only verifiable behavior here
        // without a getter is that the method returns 'this'.

        // Assertions:
        Assertions.assertSame(instance, returnedInstance);
    }
}