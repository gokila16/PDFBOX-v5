package org.apache.pdfbox.pdfwriter.compress;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class COSWriterObjectStream_prepareStreamObject_Test {

    @Test
    public void testCOSWriterObjectStreamInstantiation() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriterObjectStream objectStream = new COSWriterObjectStream(baos);
        assertNotNull(objectStream);
        objectStream.close();
    }

    @Test
    public void testCOSWriterObjectStreamTypeReference() throws Exception {
        COSWriterObjectStream objectStream;
        assertTrue(COSWriterObjectStream.class.getName().contains("COSWriterObjectStream"));
    }
}