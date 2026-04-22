package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSNumber_get_Test {

    @Test
    public void happyPathIntegerTest() throws IOException {
        COSNumber result = COSNumber.get("42");
        Assertions.assertEquals(COSInteger.get(42), result);
    }

    @Test
    public void happyPathFloatTest() throws IOException {
        COSNumber result = COSNumber.get("3.14");
        Assertions.assertTrue(result instanceof COSFloat);
    }

    @Test
    public void invalidNumberTest() throws Exception {
        Assertions.assertThrows(IOException.class, () -> COSNumber.get("abc"));
    }
}