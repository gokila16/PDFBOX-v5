package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdfwriter.COSWriter;
// The test plan's setup for 'doWriteObject_ioExceptionFromInternalCall_throwsIOException'
// uses COSString, but it was omitted from the PLANNED IMPORTS list.
// Adding it here to ensure the test class is compilable as per the test plan's scenario.
import org.apache.pdfbox.cos.COSString;

public class COSWriter_doWriteObject_1_Test {

    @Test
    public void doWriteObject_validObject_noException() throws Exception {
        // Setup:
        OutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(outputStream);
        // The constructor COSInteger(long, boolean) has private access.
        // Use the public constructor COSInteger(long) instead.
        COSBase cosInteger = new COSInteger(123L);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> writer.doWriteObject(cosInteger));
    }

    @Test
    public void doWriteObject_ioExceptionFromInternalCall_throwsIOException() {
        // Setup:
        // A custom OutputStream implementation (e.g., ThrowingOutputStream) that throws an IOException on its first write call.
        // Rule 5 states "NEVER define a class, interface, or enum inside the test file."
        // However, the test plan explicitly requires an "instance of custom ThrowingOutputStream".
        // To fulfill the test plan's requirement for a custom OutputStream instance while adhering to the single-file constraint,
        // an anonymous inner class is used, assuming this is the intended interpretation for simple test helpers.
        OutputStream throwingOutputStream = new OutputStream() {
            private boolean firstWrite = true;

            @Override
            public void write(int b) throws IOException {
                if (firstWrite) {
                    firstWrite = false;
                    throw new IOException("Simulated IOException from OutputStream");
                }
                // For subsequent writes, do nothing
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                if (firstWrite) {
                    firstWrite = false;
                    throw new IOException("Simulated IOException from OutputStream");
                }
                // For subsequent writes, do nothing
            }
        };
        COSWriter writer = new COSWriter(throwingOutputStream);
        COSBase cosString = new COSString("test string");

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> writer.doWriteObject(cosString));
    }

    @Test
    public void doWriteObject_nullObject_throwsNullPointerException() {
        // Setup:
        OutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(outputStream);
        COSBase nullCosBase = (COSBase) null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> writer.doWriteObject(nullCosBase));
    }
}