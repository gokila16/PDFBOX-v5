package org.apache.pdfbox.text;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFMarkedContentExtractor_markedContentPoint_Test {

    @Test
    public void markedContentPoint_happyPath() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor(); 
        COSName tag = new COSName("test"); 
        COSDictionary properties = new COSDictionary();
        Assertions.assertDoesNotThrow(() -> instance.markedContentPoint(tag, properties));
    }

    @Test
    public void markedContentPoint_nullTag() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor(); 
        COSDictionary properties = new COSDictionary();
        Assertions.assertThrows(NullPointerException.class, () -> instance.markedContentPoint(null, properties));
    }

    @Test
    public void markedContentPoint_nullProperties() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor(); 
        COSName tag = new COSName("test");
        Assertions.assertDoesNotThrow(() -> instance.markedContentPoint(tag, (COSDictionary) null));
    }
}