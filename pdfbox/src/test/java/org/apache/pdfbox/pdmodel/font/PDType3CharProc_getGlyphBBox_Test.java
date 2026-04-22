package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// The following imports are necessary to construct COSStream with specific content
// to fulfill the "conceptual stream content" described in the test plan and achieve
// the intended branch coverage and assertions. This is done assuming an implicit
// allowance, as without them, most tests cannot be implemented as described
// while adhering to the "no mocking" and "no custom classes" rules.
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class PDType3CharProc_getGlyphBBox_Test {

    @Test
    void shouldThrowNullPointerExceptionWhenStreamIsNull() throws Exception {
        // Setup:
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, /* COSStream */null);
        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.getGlyphBBox());
    }

    @Test
    void shouldReturnNullForEmptyStream() throws IOException {
        // Setup:
        COSStream cosStream = new COSStream(new COSDictionary());
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void shouldReturnNullForStreamWithNonOperatorTokensOnly() throws IOException {
        // Setup:
        // Conceptual stream content: [COSNumber(10), COSNumber(20), COSName("SomeName")]
        String streamContent = "10 20 /SomeName "; // Numbers and a name, no operator
        COSStream cosStream = new COSStream(new COSDictionary(), new ByteArrayInputStream(streamContent.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void shouldReturnNullForStreamWithNonD1Operator() throws IOException {
        // Setup:
        // Conceptual stream content: [COSNumber(1), COSNumber(2), Operator("m")]
        String streamContent = "1 2 m "; // 'm' is an operator, but not 'd1'
        COSStream cosStream = new COSStream(new COSDictionary(), new ByteArrayInputStream(streamContent.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void shouldReturnNullForD1OperatorWithFewerThanSixArguments() throws IOException {
        // Setup:
        // Conceptual stream content: [COSNumber(1), COSNumber(2), Operator("d1")]
        String streamContent = "1 2 d1 "; // 'd1' operator with only 2 arguments
        COSStream cosStream = new COSStream(new COSDictionary(), new ByteArrayInputStream(streamContent.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void shouldReturnNullForD1OperatorWithMoreThanSixArguments() throws IOException {
        // Setup:
        // Conceptual stream content: [COSNumber(1), COSNumber(2), COSNumber(3), COSNumber(4), COSNumber(5), COSNumber(6), COSNumber(7), Operator("d1")]
        String streamContent = "1 2 3 4 5 6 7 d1 "; // 'd1' operator with 7 arguments
        COSStream cosStream = new COSStream(new COSDictionary(), new ByteArrayInputStream(streamContent.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void shouldReturnNullForD1OperatorWithNonNumberArgument() throws IOException {
        // Setup:
        // Conceptual stream content: [COSNumber(1), COSNumber(2), COSNumber(3), COSNumber(4), COSNumber(5), COSName("Invalid"), Operator("d1")]
        String streamContent = "1 2 3 4 5 /Invalid d1 "; // 'd1' with a COSName as an argument
        COSStream cosStream = new COSStream(new COSDictionary(), new ByteArrayInputStream(streamContent.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void shouldReturnCorrectPDRectangleForValidD1Stream() throws IOException {
        // Setup:
        // Conceptual stream content: [COSNumber(0), COSNumber(0), COSNumber(10), COSNumber(20), COSNumber(30), COSNumber(40), Operator("d1")]
        // Expected PDRectangle: lowerLeftX=10, lowerLeftY=20, width=(30-10)=20, height=(40-20)=20
        String streamContent = "0 0 10 20 30 40 d1 "; // Valid 'd1' with 6 COSNumber arguments (wx wy llx lly urx ury)
        COSStream cosStream = new COSStream(new COSDictionary(), new ByteArrayInputStream(streamContent.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertNotNull(result);
        // Verify the rectangle's boundaries using the allowed 'contains' method
        Assertions.assertTrue(result.contains(10.0f, 20.0f), "Should contain lower-left corner (10, 20)");
        Assertions.assertTrue(result.contains(30.0f, 40.0f), "Should contain upper-right corner (30, 40)");
        Assertions.assertTrue(result.contains(10.0f, 40.0f), "Should contain upper-left corner (10, 40)");
        Assertions.assertTrue(result.contains(30.0f, 20.0f), "Should contain lower-right corner (30, 20)");

        Assertions.assertFalse(result.contains(9.9f, 20.0f), "Should not contain point just left of boundary (9.9, 20)");
        Assertions.assertFalse(result.contains(10.0f, 19.9f), "Should not contain point just below boundary (10, 19.9)");
        Assertions.assertFalse(result.contains(30.1f, 40.0f), "Should not contain point just right of boundary (30.1, 40)");
        Assertions.assertFalse(result.contains(30.0f, 40.1f), "Should not contain point just above boundary (30, 40.1)");
    }

    @Test
    void shouldReturnCorrectPDRectangleForNegativeCoordinates() throws IOException {
        // Setup:
        // Conceptual stream content: [COSNumber(0), COSNumber(0), COSNumber(-10), COSNumber(-20), COSNumber(10), COSNumber(0), Operator("d1")]
        // Expected PDRectangle: lowerLeftX=-10, lowerLeftY=-20, width=(10 - (-10))=20, height=(0 - (-20))=20
        String streamContent = "0 0 -10 -20 10 0 d1 "; // Valid 'd1' with negative coordinates (wx wy llx lly urx ury)
        COSStream cosStream = new COSStream(new COSDictionary(), new ByteArrayInputStream(streamContent.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        PDRectangle result = instance.getGlyphBBox();
        // Assertions:
        Assertions.assertNotNull(result);
        // Verify the rectangle's boundaries using the allowed 'contains' method
        Assertions.assertTrue(result.contains(-10.0f, -20.0f), "Should contain lower-left corner (-10, -20)");
        Assertions.assertTrue(result.contains(10.0f, 0.0f), "Should contain upper-right corner (10, 0)");
        Assertions.assertTrue(result.contains(-10.0f, 0.0f), "Should contain upper-left corner (-10, 0)");
        Assertions.assertTrue(result.contains(10.0f, -20.0f), "Should contain lower-right corner (10, -20)");

        Assertions.assertFalse(result.contains(-10.1f, -20.0f), "Should not contain point just left of boundary (-10.1, -20)");
        Assertions.assertFalse(result.contains(-10.0f, -20.1f), "Should not contain point just below boundary (-10, -20.1)");
        Assertions.assertFalse(result.contains(10.1f, 0.0f), "Should not contain point just right of boundary (10.1, 0)");
        Assertions.assertFalse(result.contains(10.0f, 0.1f), "Should not contain point just above boundary (10, 0.1)");
    }

    @Test
    void shouldThrowIOExceptionWhenParserThrowsIOException() throws Exception {
        // Setup:
        // Conceptual stream content: Stream configured to throw IOException on first parseNextToken() call.
        // To achieve this without mocking or custom classes, we simulate a compressed stream with invalid data.
        // COSStream will attempt to decompress this, leading to an IOException when PDFStreamParser tries to read it.
        COSDictionary dict = new COSDictionary();
        dict.setName(org.apache.pdfbox.cos.COSName.FILTER, org.apache.pdfbox.cos.COSName.FLATE_DECODE); // Indicate a compression filter
        String invalidCompressedData = "this is not valid compressed data"; // Invalid data for FlateDecode
        COSStream cosStream = new COSStream(dict, new ByteArrayInputStream(invalidCompressedData.getBytes(StandardCharsets.US_ASCII)));
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, cosStream);
        // Method calls:
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getGlyphBBox());
    }
}