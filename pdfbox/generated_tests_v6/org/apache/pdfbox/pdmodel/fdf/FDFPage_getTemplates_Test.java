package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFPage_getTemplates_Test {

    @Test
    public void getTemplatesReturnsListOfTemplates() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        array.add(dict1);
        array.add(dict2);
        FDFPage instance = new FDFPage(); // Ensure FDFPage is correctly imported
        instance.setItem(COSName.TEMPLATES, (COSObjectable) array); // Cast to COSObjectable
        List<FDFTemplate> templates = instance.getTemplates();
        Assertions.assertNotNull(templates);
        Assertions.assertEquals(2, templates.size());
    }

    @Test
    public void getTemplatesReturnsNullWhenNoTemplates() throws Exception {
        COSArray array = null;
        FDFPage instance = new FDFPage(); // Ensure FDFPage is correctly imported
        instance.setItem(COSName.TEMPLATES, (COSArray) null); // Cast null to COSArray
        List<FDFTemplate> templates = instance.getTemplates();
        Assertions.assertNull(templates);
    }

    @Test
    public void getTemplatesHandlesEmptyTemplatesArray() throws Exception {
        COSArray array = new COSArray();
        FDFPage instance = new FDFPage(); // Ensure FDFPage is correctly imported
        instance.setItem(COSName.TEMPLATES, (COSObjectable) array); // Cast to COSObjectable
        List<FDFTemplate> templates = instance.getTemplates();
        Assertions.assertNotNull(templates);
        Assertions.assertTrue(templates.isEmpty());
    }
}