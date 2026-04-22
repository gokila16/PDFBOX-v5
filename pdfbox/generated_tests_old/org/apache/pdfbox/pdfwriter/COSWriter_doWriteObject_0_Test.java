package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.ICOSVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSWriter_doWriteObject_0_Test {

    private COSWriter cosWriter;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        cosWriter = new COSWriter(outputStream);
    }

    @Test
    void testDoWriteObject_withValidObject_writesCorrectOutput() throws IOException {
        // Arrange
        COSObjectKey objectKey = new COSObjectKey(1, 0);
        COSBase validObject = new TestCOSBase("Sample Content");

        // Act
        cosWriter.doWriteObject(objectKey, validObject);

        // Assert
        String expectedOutput = "1 0 obj\n" + // Object number and generation
                                "Sample Content\n" + // Content of the object
                                "ENDOBJ\n"; // End of object
        String actualOutput = outputStream.toString(StandardCharsets.ISO_8859_1.name());
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    void testDoWriteObject_withNullObject_doesNotWriteAnything() throws IOException {
        // Arrange
        COSObjectKey objectKey = new COSObjectKey(2, 0);
        COSBase nullObject = null;

        // Act
        cosWriter.doWriteObject(objectKey, nullObject);

        // Assert
        String actualOutput = outputStream.toString(StandardCharsets.ISO_8859_1.name());
        assertEquals("", actualOutput); // No output expected
    }

    @Test
    void testDoWriteObject_withCOSObjectWithNullContent_doesNotWriteAnything() throws IOException {
        // Arrange
        COSObjectKey objectKey = new COSObjectKey(3, 0);
        COSBase emptyCOSObject = new TestCOSBase("");

        // Act
        cosWriter.doWriteObject(objectKey, emptyCOSObject);

        // Assert
        String actualOutput = outputStream.toString(StandardCharsets.ISO_8859_1.name());
        assertEquals("", actualOutput); // No output expected
    }

    // Simple implementation of COSBase for testing purposes
    private static class TestCOSBase extends COSBase {
        private final String content;

        public TestCOSBase(String content) {
            this.content = content;
        }

        @Override
        public String toString() {
            return content;
        }

        @Override
        public void accept(ICOSVisitor visitor) {
            // No operation for the test
        }
    }
}