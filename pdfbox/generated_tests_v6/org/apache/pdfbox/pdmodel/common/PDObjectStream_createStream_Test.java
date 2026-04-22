package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDObjectStream_createStream_Test {

    @Test
    public void createStream_happyPath() throws IOException {
        PDDocument document = new PDDocument();
        PDObjectStream strm = PDObjectStream.createStream(document);
        Assertions.assertNotNull(strm);
    }

    @Test
    public void createStream_nullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> PDObjectStream.createStream((PDDocument) null));
    }

    @Test
    public void createStream_emptyDocument() throws IOException {
        PDDocument document = new PDDocument();
        PDObjectStream strm = PDObjectStream.createStream(document);
        Assertions.assertNotNull(strm);
    }
}