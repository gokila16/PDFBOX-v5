package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Vector;

public class PDType0Font_getDisplacement_Test {

    @Test
    public void testGetDisplacementVertical() throws IOException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        int code = 1; // provide a valid vertical code
        float expectedValue = 0.5f; // provide the expected vertical displacement value
        Vector result = instance.getDisplacement(code);
        Assertions.assertEquals(new Vector(0, expectedValue), result);
    }

    @Test
    public void testGetDisplacementNonVertical() throws IOException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        int code = 2; // provide a valid non-vertical code
        Vector expectedVector = new Vector(1, 0); // provide the expected non-vertical displacement vector
        Vector result = instance.getDisplacement(code);
        Assertions.assertEquals(expectedVector, result);
    }

    @Test
    public void testGetDisplacementIOException() throws Exception {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        int invalidCode = -1; // provide an invalid code
        Assertions.assertThrows(IOException.class, () -> instance.getDisplacement(invalidCode));
    }
}