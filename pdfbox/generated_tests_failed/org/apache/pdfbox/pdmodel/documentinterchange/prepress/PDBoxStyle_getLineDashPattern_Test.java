package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;

// Assuming PDBoxStyle exists in the classpath and has the getLineDashPattern method.
// For the test to compile, a minimal PDBoxStyle class would be needed if it's not in the classpath.
// The prompt states "The class under test is PDBoxStyle. It MUST appear in the test code as a type,
// constructor call, or static reference.", implying it's an existing class we should not define.
// The COSBase type is used in the assertions but is not in the planned imports.
// To strictly adhere to "ONLY add import statements listed verbatim", COSBase will be fully qualified.
public class PDBoxStyle_getLineDashPattern_Test {

    @Test
    void getLineDashPattern_defaultInitialization() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();

        // Method calls:
        PDLineDashPattern result = instance.getLineDashPattern();

        // Assertions:
        org.apache.pdfbox.cos.COSBase cosObject = result.getCOSObject();
        assertInstanceOf(COSArray.class, cosObject);
        COSArray lineDashArray = (COSArray) cosObject;

        // lineDashArray should contain one element: the dash array 'd'
        org.apache.pdfbox.cos.COSBase dashArrayElement = lineDashArray.getObject(0);
        assertNotNull(dashArrayElement);
        assertInstanceOf(COSArray.class, dashArrayElement);
        COSArray dashArray = (COSArray) dashArrayElement;

        // dashArray should contain one element: COSInteger.THREE
        assertNotNull(dashArray.getObject(0));
        assertEquals(COSInteger.THREE, dashArray.getObject(0));
        // Verify no other elements in dashArray by checking if the next index is null
        assertNull(dashArray.getObject(1));

        // Verify no other elements in lineDashArray by checking if the next index is null
        assertNull(lineDashArray.getObject(1));
    }

    @Test
    void getLineDashPattern_existingPattern() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();

        // Method calls:
        // First call to ensure the dictionary is populated with the default pattern
        PDLineDashPattern firstResult = instance.getLineDashPattern();
        // Second call to test the scenario where the pattern already exists
        PDLineDashPattern secondResult = instance.getLineDashPattern();

        // Assertions for secondResult:
        org.apache.pdfbox.cos.COSBase cosObject = secondResult.getCOSObject();
        assertInstanceOf(COSArray.class, cosObject);
        COSArray lineDashArray = (COSArray) cosObject;

        // lineDashArray should contain one element: the dash array 'd'
        org.apache.pdfbox.cos.COSBase dashArrayElement = lineDashArray.getObject(0);
        assertNotNull(dashArrayElement);
        assertInstanceOf(COSArray.class, dashArrayElement);
        COSArray dashArray = (COSArray) dashArrayElement;

        // dashArray should contain one element: COSInteger.THREE
        assertNotNull(dashArray.getObject(0));
        assertEquals(COSInteger.THREE, dashArray.getObject(0));
        // Verify no other elements in dashArray by checking if the next index is null
        assertNull(dashArray.getObject(1));

        // Verify no other elements in lineDashArray by checking if the next index is null
        assertNull(lineDashArray.getObject(1));

        // Also assert that the returned object is the same as the one created in the first call,
        // implying it was retrieved from the dictionary.
        // Note: PDLineDashPattern wraps COSArray, so comparing the COSObject is more direct.
        assertSame(firstResult.getCOSObject(), secondResult.getCOSObject());
    }
}