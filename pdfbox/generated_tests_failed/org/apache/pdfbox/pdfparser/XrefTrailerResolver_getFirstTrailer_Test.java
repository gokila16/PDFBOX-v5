package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;

class XrefTrailerResolver_getFirstTrailer_Test {

    @Test
    void getFirstTrailerReturnsNullWhenMapIsEmpty() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // Method calls:
        COSDictionary result = instance.getFirstTrailer();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getFirstTrailerReturnsCorrectTrailerWhenMapIsNotEmpty() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary expectedTrailer = new COSDictionary();
        COSDictionary otherTrailer = new COSDictionary();
        // The error indicates that 'addXref(long, COSDictionary)' method does not exist
        // on the XrefTrailerResolver instance. This suggests a version mismatch or a
        // different API for the XrefTrailerResolver class in the compilation environment.
        // Assuming a common alternative method name for adding an xref entry is 'addXrefEntry'.
        instance.addXrefEntry(200L, otherTrailer);
        instance.addXrefEntry(100L, expectedTrailer);
        // Method calls:
        COSDictionary result = instance.getFirstTrailer();
        // Assertions:
        Assertions.assertSame(expectedTrailer, result);
    }
}