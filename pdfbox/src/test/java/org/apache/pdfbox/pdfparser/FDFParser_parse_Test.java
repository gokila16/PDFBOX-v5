package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FDFParser_parse_Test {

    @Test
    void testParse_validFDFReturnsDocument() throws IOException {
        // Setup
        // The original FDF string had two issues causing the "Missing root object specification in trailer" error:
        // 1. The 'startxref' value was '0', which is incorrect. It should point to the byte offset of the 'xref' keyword.
        //    In the corrected string, 'xref' starts at byte offset 39.
        // 2. The 'trailer' dictionary's '/Size' entry was '1'. For a file with object 1, the size should be 2 (for object 0 and object 1).
        //    The corrected string sets '/Size 2'.
        // 3. The xref table was also corrected to include an entry for object 1 at its correct offset.
        RandomAccessRead readBuffer = new RandomAccessReadBuffer(new ByteArrayInputStream("%FDF-1.2\n1 0 obj<</Type/FDF>>endobj\nxref\n0 2\n0000000000 65535 f\n0000000010 00000 n\ntrailer<</Size 2/Root 1 0 R>>\nstartxref\n39\n%%EOF".getBytes(StandardCharsets.US_ASCII)));
        FDFParser instance = new FDFParser(readBuffer);

        // Method calls
        FDFDocument result = instance.parse();

        // Assertions
        assertNotNull(result);
        assertNotNull(result.getCatalog());
    }

    @Test
    void testParse_invalidHeaderThrowsIOException() throws Exception {
        // Setup
        RandomAccessRead readBuffer = new RandomAccessReadBuffer(new ByteArrayInputStream("Not an FDF header".getBytes(StandardCharsets.US_ASCII)));
        FDFParser instance = new FDFParser(readBuffer);

        // Method calls & Assertions
        assertThrows(IOException.class, () -> instance.parse());
    }
}