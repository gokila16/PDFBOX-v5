package org.apache.pdfbox.pdmodel.font;

import java.io.ByteArrayInputStream; // Added for creating an empty InputStream
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.RandomAccessInputStream; // Added for COSStream constructor
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDType3CharProc_getGlyphBBox_Test {

    @Test
    void getGlyphBBox_validD1OperatorWithSixNumbers() throws IOException {
        // Setup:
        String streamContent = "10 20 30 40 50 60 d1";
        COSDictionary dictionary = new COSDictionary();
        // Correctly create COSStream with content using an OutputStream.
        // The COSStream constructor in PDFBox 3.x requires a RandomAccessRead (like RandomAccessInputStream)
        // and a COSDictionary. We provide an empty RandomAccessInputStream initially,
        // then write the actual content using createOutputStream().
        COSStream cosStream = new COSStream(new RandomAccessInputStream(new ByteArrayInputStream(new byte[0])), dictionary);
        java.io.OutputStream os = cosStream.createOutputStream();
        os.write(streamContent.getBytes(java.nio.charset.StandardCharsets.US_ASCII));
        os.close();

        // Create a PDType3Font instance as required by PDType3CharProc constructor.
        COSDictionary fontDictionary = new COSDictionary();
        PDType3Font type3Font = new PDType3Font(fontDictionary);

        PDType3CharProc charProc = new PDType3CharProc(type3Font, cosStream);

        // Call the method under test
        PDRectangle result = charProc.getGlyphBBox();

        // Assertions
        Assertions.assertNotNull(result, "PDRectangle should not be null for a valid d1 operator.");

        // Expected rectangle: lowerLeftX=30, lowerLeftY=40, width=20, height=20
        // This means upperRightX=50, upperRightY=60

        // Test corners and points just inside/outside boundaries using PDRectangle.contains()
        // Lower-left corner
        Assertions.assertTrue(result.contains(30.0f, 40.0f), "Lower-left corner (30,40) should be contained");
        // Upper-right corner (assuming inclusive boundaries for PDRectangle.contains)
        Assertions.assertTrue(result.contains(50.0f, 60.0f), "Upper-right corner (50,60) should be contained");
        // A point inside the rectangle
        Assertions.assertTrue(result.contains(40.0f, 50.0f), "Center point (40,50) should be contained");

        // Points just outside boundaries
        Assertions.assertFalse(result.contains(29.99f, 40.0f), "Point just left of boundary (29.99,40) should not be contained");
        Assertions.assertFalse(result.contains(30.0f, 39.99f), "Point just below boundary (30,39.99) should not be contained");
        Assertions.assertFalse(result.contains(50.01f, 60.0f), "Point just right of boundary (50.01,60) should not be contained");
        Assertions.assertFalse(result.contains(50.0f, 60.01f), "Point just above boundary (50,60.01) should not be contained");

        // Points on boundaries (edge cases)
        Assertions.assertTrue(result.contains(30.0f, 50.0f), "Point on left edge (30,50) should be contained");
        Assertions.assertTrue(result.contains(50.0f, 50.0f), "Point on right edge (50,50) should be contained");
        Assertions.assertTrue(result.contains(40.0f, 40.0f), "Point on bottom edge (40,40) should be contained");
        Assertions.assertTrue(result.contains(40.0f, 60.0f), "Point on top edge (40,60) should be contained");
    }
}