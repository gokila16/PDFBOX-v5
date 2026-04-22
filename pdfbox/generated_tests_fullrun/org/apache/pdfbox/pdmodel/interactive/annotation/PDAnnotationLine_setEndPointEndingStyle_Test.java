package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationLine_setEndPointEndingStyle_Test {

    @Test
    void setEndPointEndingStyle_nullStyle_nullCOSArray() throws Exception {
        // Setup
        // Note: The PDAnnotationLine constructor initializes the LE array to [LE_NONE, LE_NONE].
        // This test effectively checks the behavior when LE is already an array of size 2.
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        String style = (String) null;

        // Method calls
        instance.setEndPointEndingStyle(style);
        COSArray resultCOSArray = dictionary.getCOSArray(COSName.LE);

        // Assertions
        Assertions.assertNotNull(resultCOSArray);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, resultCOSArray.getName(0, null));
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, resultCOSArray.getName(1, null));
    }

    @Test
    void setEndPointEndingStyle_nullStyle_emptyCOSArray() throws Exception {
        // Setup
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        // Overwrite the default LE array set by the constructor with an empty array
        COSArray initialArray = new COSArray();
        dictionary.setItem(COSName.LE, initialArray);
        String style = (String) null;

        // Method calls
        instance.setEndPointEndingStyle(style);
        COSArray resultCOSArray = dictionary.getCOSArray(COSName.LE);

        // Assertions
        Assertions.assertNotNull(resultCOSArray);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, resultCOSArray.getName(0, null));
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, resultCOSArray.getName(1, null));
    }

    @Test
    void setEndPointEndingStyle_nullStyle_COSArrayWithSizeTwo() throws Exception {
        // Setup
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        // Overwrite the default LE array set by the constructor with a custom array
        COSArray initialArray = new COSArray();
        // Add two placeholder elements to make the array large enough for setString
        initialArray.add(new COSArray()); // Add a placeholder at index 0
        initialArray.add(new COSArray()); // Add a placeholder at index 1
        // Using setString to populate the array as COSName.getPDFName is not allowed in test code.
        // The method under test will replace the second element with a COSName.
        initialArray.setString(0, "ExistingStyle0");
        initialArray.setString(1, "ExistingStyle1");
        dictionary.setItem(COSName.LE, initialArray);
        String style = (String) null;

        // Method calls
        instance.setEndPointEndingStyle(style);
        COSArray resultCOSArray = dictionary.getCOSArray(COSName.LE);

        // Assertions
        Assertions.assertNotNull(resultCOSArray);
        // The first element remains as set (COSString), getString retrieves its value.
        Assertions.assertEquals("ExistingStyle0", resultCOSArray.getString(0, null));
        // The second element is replaced by the method under test with a COSName.
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, resultCOSArray.getName(1, null));
    }

    @Test
    void setEndPointEndingStyle_validStyle_nullCOSArray() throws Exception {
        // Setup
        // Note: The PDAnnotationLine constructor initializes the LE array to [LE_NONE, LE_NONE].
        // This test effectively checks the behavior when LE is already an array of size 2.
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        String style = "Square";

        // Method calls
        instance.setEndPointEndingStyle(style);
        COSArray resultCOSArray = dictionary.getCOSArray(COSName.LE);

        // Assertions
        Assertions.assertNotNull(resultCOSArray);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, resultCOSArray.getName(0, null));
        Assertions.assertEquals("Square", resultCOSArray.getName(1, null));
    }

    @Test
    void setEndPointEndingStyle_validStyle_emptyCOSArray() throws Exception {
        // Setup
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        // Overwrite the default LE array set by the constructor with an empty array
        COSArray initialArray = new COSArray();
        dictionary.setItem(COSName.LE, initialArray);
        String style = "Circle";

        // Method calls
        instance.setEndPointEndingStyle(style);
        COSArray resultCOSArray = dictionary.getCOSArray(COSName.LE);

        // Assertions
        Assertions.assertNotNull(resultCOSArray);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, resultCOSArray.getName(0, null));
        Assertions.assertEquals("Circle", resultCOSArray.getName(1, null));
    }

    @Test
    void setEndPointEndingStyle_validStyle_COSArrayWithSizeTwo() throws Exception {
        // Setup
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        // Overwrite the default LE array set by the constructor with a custom array
        COSArray initialArray = new COSArray();
        // Add two placeholder elements to make the array large enough for setString
        initialArray.add(new COSArray()); // Add a placeholder at index 0
        initialArray.add(new COSArray()); // Add a placeholder at index 1
        // Using setString to populate the array as COSName.getPDFName is not allowed in test code.
        // The method under test will replace the second element with a COSName.
        initialArray.setString(0, "ExistingStyleA");
        initialArray.setString(1, "ExistingStyleB");
        dictionary.setItem(COSName.LE, initialArray);
        String style = "Diamond";

        // Method calls
        instance.setEndPointEndingStyle(style);
        COSArray resultCOSArray = dictionary.getCOSArray(COSName.LE);

        // Assertions
        Assertions.assertNotNull(resultCOSArray);
        // The first element remains as set (COSString), getString retrieves its value.
        Assertions.assertEquals("ExistingStyleA", resultCOSArray.getString(0, null));
        // The second element is replaced by the method under test with a COSName.
        Assertions.assertEquals("Diamond", resultCOSArray.getName(1, null));
    }
}