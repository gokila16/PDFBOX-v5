package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFMarkedContentExtractor_xobject_Test {

    @Test
    public void testXObjectWhenCurrentMarkedContentsIsNotEmpty() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor();
        PDXObject xobject = null; // Placeholder for the actual xobject creation
        instance.xobject(xobject);
        Assertions.assertTrue(instance.currentMarkedContents.peek().containsXObject(xobject));
    }

    @Test
    public void testXObjectWhenCurrentMarkedContentsIsEmpty() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor();
        PDXObject xobject = null; // Placeholder for the actual xobject creation
        instance.xobject(xobject);
        Assertions.assertThrows(IllegalStateException.class, () -> {
            PDMarkedContent markedContent = instance.currentMarkedContents.peek();
            markedContent.addXObject(xobject);
        });
    }

    @Test
    public void testXObjectWithNullParameter() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor();
        Assertions.assertThrows(NullPointerException.class, () -> instance.xobject(null));
    }
}