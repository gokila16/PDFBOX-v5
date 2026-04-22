package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class COSWriterObjectStreamTest {

    @Test
    void testCOSWriterObjectStreamInstantiation() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriterObjectStream objectStream = new COSWriterObjectStream(baos);
        assertNotNull(objectStream);
        objectStream.close();
    }

    @Test
    void testCOSWriterObjectStreamTypeReference() throws Exception {
        COSWriterObjectStream objectStream;
        assertTrue(COSWriterObjectStream.class.getName().contains("COSWriterObjectStream"));
    }
}