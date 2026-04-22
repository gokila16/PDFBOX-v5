package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSWriter_visitFromArray_Test {

    private COSWriter cosWriter;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        cosWriter = new COSWriter(printStream);
    }

    @Test
    void testVisitFromArray_withVariousCOSBaseTypes() throws IOException {
        // Create a COSArray with different types of COSBase elements
        COSArray cosArray = new COSArray();
        cosArray.add(new COSDictionary()); // Add a dictionary
        cosArray.add(new COSArray()); // Add a nested array
        // Create a COSObject with a dummy COSBase and a COSObjectKey
        COSObjectKey key = new COSObjectKey(1, 0); // Example key
        COSObject cosObject = new COSObject(new COSDictionary(), key); // Add an object
        cosArray.add(cosObject);
        cosArray.add(COSNull.NULL); // Add a null

        // Call the method under test
        cosWriter.visitFromArray(cosArray);

        // Expected output
        String expectedOutput = "[\n" + // Opening array
                " 0 R\n" + // Reference to the first COSDictionary
                "[]\n" + // Representation of the nested empty COSArray
                "1 0 R\n" + // Reference to the COSObject
                "null\n" + // Representation of COSNull
                "]\n"; // Closing array and end of line

        // Verify the output
        assertEquals(expectedOutput, outputStream.toString());
    }
}