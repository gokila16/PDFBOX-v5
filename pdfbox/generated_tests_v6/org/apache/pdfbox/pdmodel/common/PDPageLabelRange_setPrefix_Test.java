package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageLabelRange_setPrefix_Test {

    private static final COSName KEY_PREFIX = COSName.getPDFName("Prefix");
    private PDPageLabelRange instance;

    public PDPageLabelRange_setPrefix_Test() {
        instance = new PDPageLabelRange(new COSDictionary());
    }

    @Test
    public void setPrefix_validPrefix() throws Exception {
        instance.setPrefix("test");
        Assertions.assertEquals("test", instance.root.getString(KEY_PREFIX));
    }

    @Test
    public void setPrefix_nullPrefix() throws Exception {
        instance.setPrefix((String) null);
        Assertions.assertNull(instance.root.getString(KEY_PREFIX));
    }

    @Test
    public void setPrefix_emptyString() throws Exception {
        instance.setPrefix("");
        Assertions.assertEquals("", instance.root.getString(KEY_PREFIX));
    }
}