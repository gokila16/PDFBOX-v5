package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.PDDestinationOrAction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDestination_create_Test {

    @Test
    public void testCreateWithValidCOSArrayDestination() throws IOException {
        COSBase base = new COSArray();
        COSName typeName = new COSName("Fit"); // Corrected to use the constructor
        ((COSArray) base).add(typeName);
        PDDestination retval = PDDestination.create(base);
        Assertions.assertNotNull(retval);
        Assertions.assertTrue(retval instanceof PDPageFitDestination);
    }

    @Test
    public void testCreateWithInvalidCOSArrayDestination() throws Exception {
        COSBase base = new COSArray();
        COSName typeName = new COSName("InvalidType"); // Corrected to use the constructor
        ((COSArray) base).add(typeName);
        Assertions.assertThrows(IOException.class, () -> PDDestination.create(base));
    }

    @Test
    public void testCreateWithCOSString() throws IOException {
        COSBase base = new COSString("MyDestination");
        PDDestination retval = PDDestination.create(base);
        Assertions.assertNotNull(retval);
        Assertions.assertTrue(retval instanceof PDNamedDestination);
        Assertions.assertEquals("MyDestination", ((PDNamedDestination) retval).getNamedDestination());
    }
}