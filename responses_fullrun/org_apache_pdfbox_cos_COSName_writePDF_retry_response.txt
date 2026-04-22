package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Assuming COSName and Hex utility class are available in the same package or accessible without additional imports.
// For compilation purposes, a minimal COSName class is assumed to exist with the following structure:
// package org.apache.pdfbox.cos;
// import java.io.IOException;
// import java.io.OutputStream;
// import java.nio.charset.StandardCharsets;
// public class COSName {
//     private final String name;
//     public COSName(String name) { this.name = name; }
//     public String getName() { return name; }
//     public void writePDF(OutputStream output) throws IOException { /* ... implementation ... */ }
// }
// And a Hex utility class with a static method:
// package org.apache.pdfbox.cos;
// import java.io.IOException;
// import java.io.OutputStream;
// public class Hex {
//     public static void writeHexByte(byte b, OutputStream output) throws IOException { /* ... implementation ... */ }
// }

public class COSName_writePDF_Test
{
    /**
     * writePDF_emptyName
     * Scenario: Verifies that an empty COSName writes only the leading slash.
     * Covers branches: Branch 1, Branch 2, Branch 3 (0 times).
     */
    @Test
    void writePDF_emptyName() throws IOException
    {
        COSName name = new COSName("");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        name.writePDF(outputStream);
        assertEquals("/", outputStream.toString(StandardCharsets.UTF_8.name()));
    }

    /**
     * writePDF_allowedAsciiName
     * Scenario: Verifies that a COSName with only allowed ASCII characters is written correctly without hex encoding.
     * Covers branches: Branch 1, Branch 2, Branch 3 (1+ times), Branch 4, Branch 5 (Character byte is allowed), Branch 6.
     */
    @Test
    void writePDF_allowedAsciiName() throws IOException
    {
        COSName name = new COSName("ABCabc123+-_.@*$;");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        name.writePDF(outputStream);
        assertEquals("/ABCabc123+-_.@*$;", outputStream.toString(StandardCharsets.UTF_8.name()));
    }

    /**
     * writePDF_disallowedAsciiName
     * Scenario: Verifies that a COSName with only disallowed ASCII characters is written with hex encoding.
     * Covers branches: Branch 1, Branch 2, Branch 3 (1+ times), Branch 4, Branch 5 (Character byte is disallowed), Branch 7, Branch 8.
     */
    @Test
    void writePDF_disallowedAsciiName() throws IOException
    {
        COSName name = new COSName("!#%"); // ASCII 33, 35, 37
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        name.writePDF(outputStream);
        assertEquals("/#21#23#25", outputStream.toString(StandardCharsets.UTF_8.name()));
    }

    /**
     * writePDF_mixedAsciiName
     * Scenario: Verifies that a COSName with a mix of allowed and disallowed ASCII characters is written correctly, with disallowed characters hex encoded.
     * Covers branches: Branch 1, Branch 2, Branch 3 (1+ times), Branch 4, Branch 5 (Character byte is allowed), Branch 6, Branch 5 (Character byte is disallowed), Branch 7, Branch 8.
     */
    @Test
    void writePDF_mixedAsciiName() throws IOException
    {
        COSName name = new COSName("A!B#C%");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        name.writePDF(outputStream);
        assertEquals("/A#21B#23C#25", outputStream.toString(StandardCharsets.UTF_8.name()));
    }

    /**
     * writePDF_multiByteUTF8Name
     * Scenario: Verifies that multi-byte UTF-8 characters are correctly hex encoded byte by byte.
     * Covers branches: Branch 1, Branch 2, Branch 3 (1+ times), Branch 4, Branch 5 (Character byte is disallowed), Branch 7, Branch 8.
     */
    @Test
    void writePDF_multiByteUTF8Name() throws IOException
    {
        COSName name = new COSName("€"); // Euro sign, UTF-8 bytes: E2 82 AC
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        name.writePDF(outputStream);
        assertEquals("/#E2#82#AC", outputStream.toString(StandardCharsets.UTF_8.name()));
    }

    /**
     * writePDF_ioExceptionOnInitialSlash
     * Scenario: Verifies that an IOException is thrown if the OutputStream fails on the initial '/' write.
     * Covers branches: Branch 1, Branch 9.
     */
    @Test
    void writePDF_ioExceptionOnInitialSlash() throws Exception
    {
        COSName name = new COSName("test");
        OutputStream outputStream = new OutputStream() {
            private boolean firstWrite = true;
            @Override
            public void write(int b) throws IOException {
                if (firstWrite) {
                    firstWrite = false;
                    throw new IOException("Test IOException on first write");
                }
            }
        };
        assertThrows(IOException.class, () -> name.writePDF(outputStream));
    }

    /**
     * writePDF_ioExceptionOnAllowedChar
     * Scenario: Verifies that an IOException is thrown if the OutputStream fails when writing an allowed character.
     * Covers branches: Branch 1, Branch 2, Branch 3 (1+ times), Branch 4, Branch 5 (Character byte is allowed), Branch 6, Branch 9.
     */
    @Test
    void writePDF_ioExceptionOnAllowedChar() throws Exception
    {
        COSName name = new COSName("AB");
        OutputStream outputStream = new OutputStream() {
            private int writeCount = 0;
            @Override
            public void write(int b) throws IOException {
                writeCount++;
                if (writeCount == 2) { // After '/' and 'A', fail on 'B'
                    throw new IOException("Test IOException on allowed char");
                }
            }
        };
        assertThrows(IOException.class, () -> name.writePDF(outputStream));
    }

    /**
     * writePDF_ioExceptionOnHash
     * Scenario: Verifies that an IOException is thrown if the OutputStream fails when writing the '#' for a disallowed character.
     * Covers branches: Branch 1, Branch 2, Branch 3 (1+ times), Branch 4, Branch 5 (Character byte is disallowed), Branch 7, Branch 9.
     */
    @Test
    void writePDF_ioExceptionOnHash() throws Exception
    {
        COSName name = new COSName("A!"); // '!' is disallowed
        OutputStream outputStream = new OutputStream() {
            private int writeCount = 0;
            @Override
            public void write(int b) throws IOException {
                writeCount++;
                if (writeCount == 3) { // After '/', 'A', fail on '#'
                    throw new IOException("Test IOException on hash char");
                }
            }
        };
        assertThrows(IOException.class, () -> name.writePDF(outputStream));
    }

    /**
     * writePDF_ioExceptionOnHexByte
     * Scenario: Verifies that an IOException is thrown if the OutputStream fails when writing a hex byte for a disallowed character.
     * Covers branches: Branch 1, Branch 2, Branch 3 (1+ times), Branch 4, Branch 5 (Character byte is disallowed), Branch 7, Branch 8, Branch 9.
     */
    @Test
    void writePDF_ioExceptionOnHexByte() throws Exception
    {
        COSName name = new COSName("A!"); // '!' is disallowed, hex is '21'
        OutputStream outputStream = new OutputStream() {
            private int writeCount = 0;
            @Override
            public void write(int b) throws IOException {
                writeCount++;
                if (writeCount == 4) { // After '/', 'A', '#', fail on '2' (first hex digit)
                    throw new IOException("Test IOException on hex byte");
                }
            }
        };
        assertThrows(IOException.class, () -> name.writePDF(outputStream));
    }
}