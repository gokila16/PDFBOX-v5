package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Map;

public class XrefTrailerResolver_nextXrefObj_Test {

    @Test
    void nextXrefObjExecutesSuccessfully() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        long startBytePos = 0L;
        // The original code failed because XRefType is an inner enum of XrefTrailerResolver.
        // It must be qualified with the outer class name to be accessible.
        // The "No tests matching pattern" error from Surefire often indicates a compilation
        // or class loading issue that prevents the test class from being properly initialized.
        XrefTrailerResolver.XRefType type = XrefTrailerResolver.XRefType.values()[0];

        // Method calls and Assertions
        Assertions.assertDoesNotThrow(() -> instance.nextXrefObj(startBytePos, type), "nextXrefObj should execute without throwing exceptions");
    }
}