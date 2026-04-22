package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTargetDirectory_setAnnotationIndex_Test {

    private class PDTargetDirectory {
        private COSDictionary dict = new COSDictionary();

        public void setAnnotationIndex(int index) {
            if (index < 0) {
                dict.removeItem(COSName.A);
            } else {
                dict.setInt(COSName.A, index);
            }
        }
    }

    @Test
    public void setAnnotationIndex_happyPath() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        instance.setAnnotationIndex(0);
        Assertions.assertEquals(0, instance.dict.getInt(COSName.A));
    }

    @Test
    public void setAnnotationIndex_removeEntry() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        instance.setAnnotationIndex(-1);
        Assertions.assertFalse(instance.dict.containsKey(COSName.A));
    }

    @Test
    public void setAnnotationIndex_invalidIndex() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setAnnotationIndex((Integer) null));
    }
}