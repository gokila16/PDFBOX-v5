package org.apache.pdfbox.cos;

import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSBoolean_writePDF_Test {

    private static final byte[] TRUE_BYTES = new byte[]{/* byte sequence for true */};
    private static final byte[] FALSE_BYTES = new byte[]{/* byte sequence for false */};

    private final COSBoolean instanceTrue = COSBoolean.TRUE; // Use public static instance
    private final COSBoolean instanceFalse = COSBoolean.FALSE; // Use public static instance

    @Test
    public void testWritePDFWithTrueValue() throws IOException {
        OutputStream outputStream = new ByteArrayOutputStream();
        instanceTrue.writePDF(outputStream);
        Assertions.assertArrayEquals(TRUE_BYTES, ((ByteArrayOutputStream) outputStream).toByteArray());
    }

    @Test
    public void testWritePDFWithFalseValue() throws IOException {
        OutputStream outputStream = new ByteArrayOutputStream();
        instanceFalse.writePDF(outputStream);
        Assertions.assertArrayEquals(FALSE_BYTES, ((ByteArrayOutputStream) outputStream).toByteArray());
    }

    @Test
    public void testWritePDFWithNullOutputStream() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instanceTrue.writePDF((OutputStream) null));
    }
}