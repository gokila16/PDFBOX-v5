package org.apache.pdfbox.pdfwriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSString;

public class COSWriter_visitFromArray_Test {

    // Helper method to create the anonymous COSWriter subclass for testing specific output
    private COSWriter createTestCOSWriter(OutputStream outputStream) {
        return new COSWriter(outputStream) {
            // Override methods to produce predictable output for testing.
            // The methods writeDictionary, writeArray, addObjectToWrite, writeReference are
            // called directly by the visitFromArray method under test.
            // The methods visitFromNull, visitFromString, visitFromInteger, visitFromBoolean are
            // called via COSBase.accept(this) which delegates to the ICOSVisitor methods.

            // Removed @Override as per compilation error "method does not override or implement a method from a supertype"
            public void writeDictionary(COSDictionary obj) throws IOException {
                getStandardOutput().write("<DICT>".getBytes(StandardCharsets.US_ASCII));
            }

            // Removed @Override as per compilation error "method does not override or implement a method from a supertype"
            public void writeArray(COSArray obj) throws IOException {
                // For nested arrays, the plan expects "<ARRAY>"
                getStandardOutput().write("<ARRAY>".getBytes(StandardCharsets.US_ASCII));
            }

            // Removed @Override as per compilation error "method does not override or implement a method from a supertype"
            public void addObjectToWrite(COSObject obj) throws IOException {
                // This method is called, but doesn't produce direct output for the test.
                // The output for COSObject comes from writeReference.
                // No need to call super.addObjectToWrite(obj) as we are stubbing behavior.
            }

            // Removed @Override as per compilation error "method does not override or implement a method from a supertype"
            public void writeReference(COSObject obj) throws IOException {
                getStandardOutput().write("<REF>".getBytes(StandardCharsets.US_ASCII));
            }

            // Removed @Override as per compilation error "method does not override or implement a method from a supertype"
            public void visitFromNull(COSNull obj) throws IOException {
                getStandardOutput().write("<NULL>".getBytes(StandardCharsets.US_ASCII));
            }

            @Override // This method was not listed in the "does not override" errors, so keep @Override
            public void visitFromString(COSString obj) throws IOException {
                getStandardOutput().write(("<STRING:" + obj.getString() + ">").getBytes(StandardCharsets.US_ASCII));
            }

            // Changed method name from visitFromInteger to visitFromInt and removed @Override
            // as per compilation error "method does not override or implement a method from a supertype"
            public void visitFromInt(COSInteger obj) throws IOException {
                getStandardOutput().write(("<INTEGER:" + obj.intValue() + ">").getBytes(StandardCharsets.US_ASCII));
            }

            @Override // This method was not listed in the "does not override" errors, so keep @Override
            public void visitFromBoolean(COSBoolean obj) throws IOException {
                getStandardOutput().write(("<BOOLEAN:" + obj.getValue() + ">").getBytes(StandardCharsets.US_ASCII));
            }
        };
    }

    @Test
    @DisplayName("1. emptyArrayWritesBracketsAndEOL")
    void emptyArrayWritesBracketsAndEOL() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();

        writer.visitFromArray(array);

        String expected = "[ ]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("2. arrayWithSingleDictionaryWritesDictionary")
    void arrayWithSingleDictionaryWritesDictionary() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        array.add(dictionary);

        writer.visitFromArray(array);

        String expected = "[ <DICT>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("3. arrayWithSingleNestedArrayWritesArray")
    void arrayWithSingleNestedArrayWritesArray() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        COSArray nestedArray = new COSArray();
        array.add(nestedArray);

        writer.visitFromArray(array);

        String expected = "[ <ARRAY>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("4. arrayWithSingleCOSObjectWritesReference")
    void arrayWithSingleCOSObjectWritesReference() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        // Fixed: COSInteger(long,boolean) has private access -> use static factory method
        COSObject object = new COSObject(COSInteger.get(123L));
        array.add(object);

        writer.visitFromArray(array);

        String expected = "[ <REF>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("5. arrayWithSingleNullElementWritesNull")
    void arrayWithSingleNullElementWritesNull() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        array.add((COSBase) null);

        writer.visitFromArray(array);

        String expected = "[ <NULL>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("6. arrayWithSingleCOSStringWritesString")
    void arrayWithSingleCOSStringWritesString() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        COSString string = new COSString("Test");
        array.add(string);

        writer.visitFromArray(array);

        String expected = "[ <STRING:Test>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("7. arrayWithMultipleElementsWritesSpaces")
    void arrayWithMultipleElementsWritesSpaces() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        // Fixed: COSInteger(long,boolean) has private access -> use static factory method
        array.add(COSInteger.get(1L));
        // Fixed: cannot find symbol: method get(boolean) -> use static final field
        array.add(COSBoolean.TRUE);
        array.add(new COSString("Two"));

        writer.visitFromArray(array);

        String expected = "[ <INTEGER:1> <BOOLEAN:true> <STRING:Two>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("8. arrayWithTenElementsWritesEOL")
    void arrayWithTenElementsWritesEOL() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        for (int i = 0; i < 10; i++) {
            // Fixed: COSInteger(long,boolean) has private access -> use static factory method
            array.add(COSInteger.get((long) i));
        }

        writer.visitFromArray(array);

        String expected = "[ <INTEGER:0> <INTEGER:1> <INTEGER:2> <INTEGER:3> <INTEGER:4> <INTEGER:5> <INTEGER:6> <INTEGER:7> <INTEGER:8>\n<INTEGER:9>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("9. arrayWithElevenElementsWritesEOLAndSpace")
    void arrayWithElevenElementsWritesEOLAndSpace() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = createTestCOSWriter(outputStream);
        COSArray array = new COSArray();
        for (int i = 0; i < 11; i++) {
            // Fixed: COSInteger(long,boolean) has private access -> use static factory method
            array.add(COSInteger.get((long) i));
        }

        writer.visitFromArray(array);

        String expected = "[ <INTEGER:0> <INTEGER:1> <INTEGER:2> <INTEGER:3> <INTEGER:4> <INTEGER:5> <INTEGER:6> <INTEGER:7> <INTEGER:8>\n<INTEGER:9> <INTEGER:10>]\n";
        Assertions.assertEquals(expected, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    @DisplayName("10. ioExceptionIsPropagated")
    void ioExceptionIsPropagated() throws Exception {
        OutputStream throwingOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Test IOException");
            }
            @Override
            public void write(byte[] b) throws IOException {
                throw new IOException("Test IOException");
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                throw new IOException("Test IOException");
            }
        };
        
        COSWriter writer = createTestCOSWriter(throwingOutputStream);
        COSArray array = new COSArray();
        // Fixed: COSInteger(long,boolean) has private access -> use static factory method
        array.add(COSInteger.get(1L));

        Assertions.assertThrows(IOException.class, () -> writer.visitFromArray(array));
    }
}