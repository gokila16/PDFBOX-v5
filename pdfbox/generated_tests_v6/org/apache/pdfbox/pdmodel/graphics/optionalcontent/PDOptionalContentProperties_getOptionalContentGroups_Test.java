package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOptionalContentProperties_getOptionalContentGroups_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        COSArray ocgs = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        ocgs.add(dictionary);
        instance.setItem(COSName.OCGs, ocgs); // Corrected line
        Collection<PDOptionalContentGroup> result = instance.getOptionalContentGroups();
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(1, result.size());
    }

    @Test
    public void emptyCollectionTest() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        COSArray ocgs = new COSArray();
        instance.setItem(COSName.OCGs, ocgs); // Corrected line
        Collection<PDOptionalContentGroup> result = instance.getOptionalContentGroups();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void nullOCGsTest() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        // No OCGs set, simulating a null scenario
        Assertions.assertThrows(NullPointerException.class, () -> instance.getOptionalContentGroups());
    }
}