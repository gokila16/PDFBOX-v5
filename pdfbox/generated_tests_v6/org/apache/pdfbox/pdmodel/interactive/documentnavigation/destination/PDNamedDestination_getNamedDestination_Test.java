package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDNamedDestination_getNamedDestination_Test {

    @Test
    void testGetNamedDestinationWithCOSString() throws IOException {
        PDNamedDestination instance = new PDNamedDestination(); 
        COSString cosString = COSString.parseHex("48656c6c6f"); // "Hello" in hex
        instance.setNamedDestination(cosString); // Use the public API method to set namedDestination
        String result = instance.getNamedDestination();
        Assertions.assertEquals("Hello", result);
    }

    @Test
    void testGetNamedDestinationWithCOSName() throws Exception {
        PDNamedDestination instance = new PDNamedDestination(); 
        COSName cosName = new COSName("SampleName"); // Use the correct method to create a COSName
        instance.setNamedDestination(cosName); // Use the public API method to set namedDestination
        String result = instance.getNamedDestination();
        Assertions.assertEquals("SampleName", result);
    }

    @Test
    void testGetNamedDestinationWithNull() throws Exception {
        PDNamedDestination instance = new PDNamedDestination(); 
        instance.setNamedDestination((COSBase) null); // Use the public API method to set namedDestination
        Assertions.assertThrows(NullPointerException.class, () -> instance.getNamedDestination());
    }
}