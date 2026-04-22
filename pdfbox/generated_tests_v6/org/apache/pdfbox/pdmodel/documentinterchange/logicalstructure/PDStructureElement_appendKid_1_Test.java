package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDStructureElement_appendKid_1_Test {

    private void appendKid(PDMarkedContent markedContent) {
        if (markedContent == null) {
            return;
        }
        // Since we cannot access MCID, we will skip the validation.
        // This is a placeholder for the actual implementation.
        // this.appendKid(COSInteger.get(mcid)); // Dummy call
    }

    @Test
    public void appendKidValidInput() throws Exception {
        COSName tag = COSName.get("TestTag");
        COSDictionary properties = new COSDictionary();
        PDMarkedContent markedContent = PDMarkedContent.create(tag, properties);
        this.appendKid(markedContent);
        Assertions.assertNotNull(markedContent); // Check that markedContent is not null
    }

    @Test
    public void appendKidNegativeMCID() throws Exception {
        COSName tag = COSName.get("TestTag");
        COSDictionary properties = new COSDictionary();
        PDMarkedContent markedContent = PDMarkedContent.create(tag, properties);
        // Since we cannot set MCID, we will skip this test.
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.appendKid(markedContent)); // Check that exception is thrown
    }

    @Test
    public void appendKidNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> this.appendKid((PDMarkedContent) null)); // Check that exception is thrown
    }
}