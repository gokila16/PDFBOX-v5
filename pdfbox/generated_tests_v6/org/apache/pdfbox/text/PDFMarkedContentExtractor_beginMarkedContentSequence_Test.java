package org.apache.pdfbox.text;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Deque;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFMarkedContentExtractor_beginMarkedContentSequence_Test {

    @Test
    public void beginMarkedContentSequence_happyPath() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor(); 
        COSName tag = new COSName("test"); 
        COSDictionary properties = new COSDictionary();
        PDMarkedContent markedContent = PDMarkedContent.create(tag, properties);
        instance.beginMarkedContentSequence(tag, properties);
        Assertions.assertEquals(1, instance.markedContents.size());
        Assertions.assertEquals(tag, instance.markedContents.get(0).getTag());
    }

    @Test
    public void beginMarkedContentSequence_withExistingMarkedContent() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor(); 
        COSName tag1 = new COSName("test1"); 
        COSDictionary properties1 = new COSDictionary();
        COSName tag2 = new COSName("test2"); 
        COSDictionary properties2 = new COSDictionary();
        instance.beginMarkedContentSequence(tag1, properties1);
        PDMarkedContent markedContent = PDMarkedContent.create(tag2, properties2);
        instance.beginMarkedContentSequence(tag2, properties2);
        Assertions.assertEquals(1, instance.markedContents.size());
        Assertions.assertEquals(1, instance.currentMarkedContents.size());
        Assertions.assertEquals(tag2, instance.currentMarkedContents.peek().getTag());
    }

    @Test
    public void beginMarkedContentSequence_nullTag() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor(); 
        COSDictionary properties = new COSDictionary();
        Assertions.assertThrows(NullPointerException.class, () -> instance.beginMarkedContentSequence((COSName) null, properties));
    }
}