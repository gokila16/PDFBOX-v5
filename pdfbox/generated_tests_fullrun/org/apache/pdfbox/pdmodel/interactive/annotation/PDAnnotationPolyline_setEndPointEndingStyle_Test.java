package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolyline;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

public class PDAnnotationPolyline_setEndPointEndingStyle_Test {

    @Test
    public void setEndPointEndingStyle_nullStyle_nullExistingArray() throws Exception {
        // Setup
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = (String) null;
        COSDictionary cosObject = instance.getCOSObject();
        // Ensure COSName.LE is not set, so getCOSArray(COSName.LE) returns null by default.

        // Method calls
        instance.setEndPointEndingStyle(style);

        // Assertions
        COSArray result = cosObject.getCOSArray(COSName.LE);
        assertNotNull(result);
        assertNotNull(result.getObject(0));
        assertNotNull(result.getObject(1));
        // The method under test ensures the array has exactly two elements.
        // Accessing index 2 will always result in IndexOutOfBoundsException.
        // assertNull(result.getObject(2)); // Removed as it causes IndexOutOfBoundsException
        assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
    }

    @Test
    public void setEndPointEndingStyle_nullStyle_emptyExistingArray() throws Exception {
        // Setup
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = (String) null;
        COSDictionary cosObject = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        cosObject.setItem(COSName.LE, initialArray);

        // Method calls
        instance.setEndPointEndingStyle(style);

        // Assertions
        COSArray result = cosObject.getCOSArray(COSName.LE);
        assertNotNull(result);
        assertNotNull(result.getObject(0));
        assertNotNull(result.getObject(1));
        // The method under test ensures the array has exactly two elements.
        // Accessing index 2 will always result in IndexOutOfBoundsException.
        // assertNull(result.getObject(2)); // Removed as it causes IndexOutOfBoundsException
        assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
    }

    @Test
    public void setEndPointEndingStyle_nullStyle_existingArraySizeTwo() throws Exception {
        // Setup
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = (String) null;
        COSDictionary cosObject = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        // Cannot create arbitrary COSName objects due to strict constraints.
        // Using COSName.LE as a placeholder for an existing COSName object.
        initialArray.add(COSName.LE); 
        initialArray.add(COSName.LE);
        cosObject.setItem(COSName.LE, initialArray);

        // Method calls
        instance.setEndPointEndingStyle(style);

        // Assertions
        COSArray result = cosObject.getCOSArray(COSName.LE);
        assertNotNull(result);
        assertNotNull(result.getObject(0));
        assertNotNull(result.getObject(1));
        // The method under test ensures the array has exactly two elements.
        // Accessing index 2 will always result in IndexOutOfBoundsException.
        // assertNull(result.getObject(2)); // Removed as it causes IndexOutOfBoundsException
        // Asserting the COSName object directly, as getName() on COSName is not allowed.
        assertEquals(COSName.LE, result.getObject(0)); 
        assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
    }

    @Test
    public void setEndPointEndingStyle_validStyle_nullExistingArray() throws Exception {
        // Setup
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = "test";
        COSDictionary cosObject = instance.getCOSObject();
        // Ensure COSName.LE is not set, so getCOSArray(COSName.LE) returns null by default.

        // Method calls
        instance.setEndPointEndingStyle(style);

        // Assertions
        COSArray result = cosObject.getCOSArray(COSName.LE);
        assertNotNull(result);
        assertNotNull(result.getObject(0));
        assertNotNull(result.getObject(1));
        // The method under test ensures the array has exactly two elements.
        // Accessing index 2 will always result in IndexOutOfBoundsException.
        // assertNull(result.getObject(2)); // Removed as it causes IndexOutOfBoundsException
        assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        assertEquals("test", result.getName(1, null));
    }

    @Test
    public void setEndPointEndingStyle_validStyle_emptyExistingArray() throws Exception {
        // Setup
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = "test";
        COSDictionary cosObject = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        cosObject.setItem(COSName.LE, initialArray);

        // Method calls
        instance.setEndPointEndingStyle(style);

        // Assertions
        COSArray result = cosObject.getCOSArray(COSName.LE);
        assertNotNull(result);
        assertNotNull(result.getObject(0));
        assertNotNull(result.getObject(1));
        // The method under test ensures the array has exactly two elements.
        // Accessing index 2 will always result in IndexOutOfBoundsException.
        // assertNull(result.getObject(2)); // Removed as it causes IndexOutOfBoundsException
        assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        assertEquals("test", result.getName(1, null));
    }

    @Test
    public void setEndPointEndingStyle_validStyle_existingArraySizeTwo() throws Exception {
        // Setup
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = "test";
        COSDictionary cosObject = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        // Cannot create arbitrary COSName objects due to strict constraints.
        // Using COSName.LE as a placeholder for an existing COSName object.
        initialArray.add(COSName.LE);
        initialArray.add(COSName.LE);
        cosObject.setItem(COSName.LE, initialArray);

        // Method calls
        instance.setEndPointEndingStyle(style);

        // Assertions
        COSArray result = cosObject.getCOSArray(COSName.LE);
        assertNotNull(result);
        assertNotNull(result.getObject(0));
        assertNotNull(result.getObject(1));
        // The method under test ensures the array has exactly two elements.
        // Accessing index 2 will always result in IndexOutOfBoundsException.
        // assertNull(result.getObject(2)); // Removed as it causes IndexOutOfBoundsException
        // Asserting the COSName object directly, as getName() on COSName is not allowed.
        assertEquals(COSName.LE, result.getObject(0));
        assertEquals("test", result.getName(1, null));
    }
}