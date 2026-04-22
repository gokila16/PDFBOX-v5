package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDStream_getMetadata_Test {

    @Test
    public void happyPathGetMetadataTest() throws IOException, URISyntaxException {
        COSStream validStream = new COSStream(); // TODO: Construct a valid COSStream
        COSBase metadataBase = validStream; // Simulate the metadata being a COSStream
        PDDocument document = new PDDocument(); // TODO: Construct a PDDocument
        document.getDocumentCatalog().getCOSObject().setItem(COSName.METADATA, metadataBase);
        
        PDMetadata metadata = document.getDocumentCatalog().getMetadata();
        Assertions.assertNotNull(metadata);
    }

    @Test
    public void nullMetadataTest() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument(); // TODO: Construct a PDDocument
        document.getDocumentCatalog().getCOSObject().setItem(COSName.METADATA, COSNull.NULL);
        
        PDMetadata metadata = document.getDocumentCatalog().getMetadata();
        Assertions.assertNull(metadata);
    }

    @Test
    public void illegalStateExceptionTest() throws IOException, URISyntaxException {
        COSBase invalidMetadata = (COSBase) null; // TODO: Construct an invalid COSBase that is neither COSStream nor COSNull
        PDDocument document = new PDDocument(); // TODO: Construct a PDDocument
        document.getDocumentCatalog().getCOSObject().setItem(COSName.METADATA, invalidMetadata);
        
        Assertions.assertThrows(IllegalStateException.class, () -> document.getDocumentCatalog().getMetadata());
    }
}