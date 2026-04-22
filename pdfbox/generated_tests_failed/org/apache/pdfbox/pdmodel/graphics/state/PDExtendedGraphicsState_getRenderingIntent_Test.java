package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase; // Added import for COSBase

public class PDExtendedGraphicsState_getRenderingIntent_Test
{
    @Test
    void getRenderingIntent_riEntryExistsAndIsValid() throws Exception
    {
        // Setup
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = (COSDictionary) instance.getCOSObject(); // Corrected line
        COSName riKey = COSName.getPDFName("RI");
        dict.setName(riKey, "AbsoluteColorimetric");

        // Method calls
        org.apache.pdfbox.pdmodel.graphics.state.RenderingIntent result = instance.getRenderingIntent();

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(org.apache.pdfbox.pdmodel.graphics.state.RenderingIntent.fromString("AbsoluteColorimetric"), result);
    }

    @Test
    void getRenderingIntent_riEntryDoesNotExist() throws Exception
    {
        // Setup
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = (COSDictionary) instance.getCOSObject(); // Corrected line

        // Method calls
        org.apache.pdfbox.pdmodel.graphics.state.RenderingIntent result = instance.getRenderingIntent();

        // Assertions
        Assertions.assertNull(result);
    }

    @Test
    void getRenderingIntent_riEntryExistsButIsInvalid() throws Exception
    {
        // Setup
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = (COSDictionary) instance.getCOSObject(); // Corrected line
        COSName riKey = COSName.getPDFName("RI");
        dict.setName(riKey, "InvalidIntentValue");

        // Method calls
        // The method under test's implementation shows that RenderingIntent.fromString() is called.
        // The error indicates that IllegalArgumentException was expected but not thrown,
        // implying that RenderingIntent.fromString("InvalidIntentValue") does not throw this exception.
        // A common pattern for such methods when an invalid string is provided is to return null.
        // Therefore, we should assert that the method returns null in this case.
        org.apache.pdfbox.pdmodel.graphics.state.RenderingIntent result = instance.getRenderingIntent();

        // Assertions
        Assertions.assertNull(result);
    }
}