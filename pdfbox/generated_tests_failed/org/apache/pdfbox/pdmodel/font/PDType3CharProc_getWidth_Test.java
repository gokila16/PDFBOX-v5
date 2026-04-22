package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
// Removed: import org.apache.pdfbox.io.RandomAccessRead; // This import was causing the type incompatibility
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

class PDType3CharProc_getWidth_Test {

    @Test
    void getWidthReturnsCorrectValueForD0Operator() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: Changed constructor call to use COSStream(COSDictionary) to avoid RandomAccessRead/RandomAccessStreamCache incompatibility
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("10 d0".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(10.0f, result, 0.001f);
    }

    @Test
    void getWidthReturnsCorrectValueForD1Operator() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: Changed constructor call to use COSStream(COSDictionary)
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("20 30 d1".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(20.0f, result, 0.001f);
    }

    @Test
    void getWidthThrowsIOExceptionForUnexpectedEndOfStream() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: Changed constructor call to use COSStream(COSDictionary)
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = null;
        try {
            os = cosStream.createOutputStream();
            os.write("10 20".getBytes(StandardCharsets.US_ASCII));
        } catch (IOException e) {
            Assertions.fail("Failed to write to stream: " + e.getMessage());
        } finally {
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e) {
                    Assertions.fail("Failed to close stream: " + e.getMessage());
                }
            }
        }
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        Executable executable = () -> instance.getWidth();

        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, executable);
        Assertions.assertEquals("Unexpected end of stream", thrown.getMessage());
    }

    @Test
    void getWidthThrowsIOExceptionForEmptyStream() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: Changed constructor call to use COSStream(COSDictionary)
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = null;
        try {
            os = cosStream.createOutputStream();
            os.close(); // Empty stream
        } catch (IOException e) {
            Assertions.fail("Failed to create/close stream: " + e.getMessage());
        }
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        Executable executable = () -> instance.getWidth();

        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, executable);
        Assertions.assertEquals("Unexpected end of stream", thrown.getMessage());
    }

    @Test
    void getWidthThrowsIOExceptionWhenFirstArgumentIsNotNumber() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: Changed constructor call to use COSStream(COSDictionary)
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = null;
        try {
            os = cosStream.createOutputStream();
            os.write("(abc) d0".getBytes(StandardCharsets.US_ASCII));
        } catch (IOException e) {
            Assertions.fail("Failed to write to stream: " + e.getMessage());
        } finally {
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e) {
                    Assertions.fail("Failed to close stream: " + e.getMessage());
                }
            }
        }
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        Executable executable = () -> instance.getWidth();

        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, executable);
        Assertions.assertTrue(thrown.getMessage().contains("first argument was not a number"));
    }

    @Test
    void getWidthThrowsIOExceptionWhenOperatorIsNotD0OrD1() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: Changed constructor call to use COSStream(COSDictionary)
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = null;
        try {
            os = cosStream.createOutputStream();
            os.write("10 other_op".getBytes(StandardCharsets.US_ASCII));
        } catch (IOException e) {
            Assertions.fail("Failed to write to stream: " + e.getMessage());
        } finally {
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e) {
                    Assertions.fail("Failed to close stream: " + e.getMessage());
                }
            }
        }
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        Executable executable = () -> instance.getWidth();

        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, executable);
        Assertions.assertTrue(thrown.getMessage().contains("did not have d0 or d1 as first operator"));
    }

    @Test
    void getWidthThrowsIOExceptionWhenNoArgumentsForOperator() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Fix: Changed constructor call to use COSStream(COSDictionary)
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = null;
        try {
            os = cosStream.createOutputStream();
            os.write("d0".getBytes(StandardCharsets.US_ASCII));
        } catch (IOException e) {
            Assertions.fail("Failed to write to stream: " + e.getMessage());
        } finally {
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e) {
                    Assertions.fail("Failed to close stream: " + e.getMessage());
                }
            }
        }
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        Executable executable = () -> instance.getWidth();

        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, executable);
        Assertions.assertTrue(thrown.getMessage().contains("first argument was not a number"));
    }
}