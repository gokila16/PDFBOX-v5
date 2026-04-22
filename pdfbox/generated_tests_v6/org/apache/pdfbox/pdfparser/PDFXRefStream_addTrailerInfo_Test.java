package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFXRefStream_addTrailerInfo_Test {

    @Test
    public void addTrailerInfo_happyPath() throws IOException {
        PDFXRefStream instance = new PDFXRefStream((COSDocument) null);
        COSDictionary trailerDict = new COSDictionary();
        trailerDict.setItem(COSName.INFO, new COSString("Info Value"));
        trailerDict.setItem(COSName.ROOT, new COSDictionary());
        trailerDict.setItem(COSName.ENCRYPT, new COSDictionary());
        trailerDict.setItem(COSName.ID, new COSArray());
        trailerDict.setItem(COSName.PREV, new COSInteger(1L, false));
        
        instance.addTrailerInfo(trailerDict);
        
        Assertions.assertTrue(instance.stream.containsValue(new COSString("Info Value")));
        Assertions.assertTrue(instance.stream.containsValue(new COSDictionary()));
        Assertions.assertTrue(instance.stream.containsValue(new COSDictionary()));
        Assertions.assertTrue(instance.stream.containsValue(new COSArray()));
        Assertions.assertTrue(instance.stream.containsValue(new COSInteger(1L, false)));
    }

    @Test
    public void addTrailerInfo_edgeCase_emptyDictionary() throws IOException {
        PDFXRefStream instance = new PDFXRefStream((COSDocument) null);
        COSDictionary trailerDict = new COSDictionary();
        
        instance.addTrailerInfo(trailerDict);
        
        Assertions.assertTrue(instance.stream.isEmpty());
    }

    @Test
    public void addTrailerInfo_exceptionHandling_nullInput() throws Exception {
        PDFXRefStream instance = new PDFXRefStream((COSDocument) null);
        
        Assertions.assertThrows(NullPointerException.class, () -> instance.addTrailerInfo(null));
    }
}