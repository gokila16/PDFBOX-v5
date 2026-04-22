package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;

public class PDResources_getPattern_Test {

    @Test
    void testGetPatternWithNullName() throws IOException {
        // Receiver (declaring class instance):
        PDResources instance = new PDResources();

        // Parameter 1: COSName name
        // COSName.getPDFName is a hallucinated method.
        // As no other COSName construction method is allowed, we use null.
        COSName name = (COSName) null;

        // Call the method under test
        PDAbstractPattern result = instance.getPattern(name);

        // Assertions
        // For a newly created PDResources, a null pattern name should return null
        assertNull(result, "getPattern should return null for a null pattern name.");
    }
}