package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSStream;
import java.lang.IllegalStateException;

public class PDStream_getMetadata_Test {

    @Test
    public void getMetadata_returnsPDMetadata_whenCOSStreamPresent() throws Exception {
        // Setup:
        COSDocument cosDocument = new COSDocument();
        COSStream baseStream = cosDocument.createCOSStream();
        PDStream pdStream = new PDStream(baseStream);
        COSStream metadataCOSStream = cosDocument.createCOSStream();
        COSDictionary pdStreamDictionary = pdStream.getCOSObject();
        pdStreamDictionary.setItem(COSName.METADATA, metadataCOSStream);

        // Method calls:
        org.apache.pdfbox.pdmodel.common.PDMetadata result = pdStream.getMetadata();
        cosDocument.close();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(org.apache.pdfbox.pdmodel.common.PDMetadata.class, result);
    }

    @Test
    public void getMetadata_returnsNull_whenCOSNullPresent() throws Exception {
        // Setup:
        COSDocument cosDocument = new COSDocument();
        COSStream baseStream = cosDocument.createCOSStream();
        PDStream pdStream = new PDStream(baseStream);
        COSDictionary pdStreamDictionary = pdStream.getCOSObject();
        pdStreamDictionary.setItem(COSName.METADATA, COSNull.NULL);

        // Method calls:
        org.apache.pdfbox.pdmodel.common.PDMetadata result = pdStream.getMetadata();
        cosDocument.close();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getMetadata_returnsNull_whenMetadataEntryMissing() throws Exception {
        // Setup:
        COSDocument cosDocument = new COSDocument();
        COSStream baseStream = cosDocument.createCOSStream();
        PDStream pdStream = new PDStream(baseStream);
        // METADATA entry is not set, so it's missing

        // Method calls:
        org.apache.pdfbox.pdmodel.common.PDMetadata result = pdStream.getMetadata();
        cosDocument.close();

        // Assertions:
        Assertions.assertNull(result);
    }
}