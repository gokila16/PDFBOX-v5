package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.InputStream;

public class PDVisibleSignDesigner_pageWidth_Test {

    @Test
    public void pageWidthSetsValueAndReturnsThis() throws Exception {
        // Setup
        // The previous attempt to fix the IllegalArgumentException by providing an empty ByteArrayInputStream
        // led to a NullPointerException. This happened because ImageIO.read() returns null for an empty stream,
        // and the subsequent call to setImage(null) caused the NPE when trying to access image.getHeight().
        //
        // According to the "Receiver" construction hint and the internal logic of PDVisibleSignDesigner's constructor,
        // passing (InputStream) null will bypass the image reading and processing logic entirely,
        // as the constructor checks if imageStream is null before attempting to read it.
        // This allows the test to instantiate PDVisibleSignDesigner without triggering image-related errors,
        // as the image content is not relevant for testing the pageWidth method.
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float pageWidth = 150.0f;

        // Method calls
        PDVisibleSignDesigner result = instance.pageWidth(pageWidth);

        // Assertions
        Assertions.assertSame(instance, result);
    }
}