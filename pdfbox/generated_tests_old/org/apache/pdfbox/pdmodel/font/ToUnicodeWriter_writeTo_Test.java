package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ToUnicodeWriter_writeTo_Test {

    @Test
    void testWriteTo() throws IOException {
        // Arrange
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ToUnicodeWriter toUnicodeWriter = new ToUnicodeWriter();
        
        // Act
        toUnicodeWriter.writeTo(outputStream);

        // Assert
        String expectedOutput = "/CIDInit /ProcSet findresource begin\n" +
                "12 dict begin\n" +
                "begincmap\n" +
                "/CIDSystemInfo\n" +
                "<< /Registry (Adobe)\n" +
                "/Ordering (UCS)\n" +
                "/Supplement 0\n" +
                ">> def\n" +
                "/CMapName /Adobe-Identity-UCS def\n" +
                "/CMapType 2 def\n" +
                "1 begincodespacerange\n" +
                "<0000> <FFFF>\n" +
                "endcodespacerange\n" +
                "endcmap\n" +
                "CMapName currentdict /CMap defineresource pop\n" +
                "end\n" +
                "end\n";

        String actualOutput = outputStream.toString(StandardCharsets.US_ASCII.name());
        
        // Normalize line endings and trim whitespace for comparison
        assertEquals(expectedOutput.trim(), actualOutput.trim());
    }
}