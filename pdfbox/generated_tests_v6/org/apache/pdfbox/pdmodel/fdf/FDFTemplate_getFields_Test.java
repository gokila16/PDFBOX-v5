package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFTemplate_getFields_Test {

    @Test
    void happyPathGetFields() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        array.add(dict1);
        array.add(dict2);
        FDFTemplate instance = new FDFTemplate(); // Ensure FDFTemplate is imported correctly
        instance.template.setItem(COSName.FIELDS, array);
        List<FDFField> fields = instance.getFields();
        Assertions.assertNotNull(fields);
        Assertions.assertEquals(2, fields.size());
    }

    @Test
    void nullFieldsArray() throws Exception {
        FDFTemplate instance = new FDFTemplate(); // Ensure FDFTemplate is imported correctly
        instance.template.setItem(COSName.FIELDS, (COSArray) null);
        List<FDFField> fields = instance.getFields();
        Assertions.assertNull(fields);
    }

    @Test
    void emptyFieldsArray() throws Exception {
        COSArray array = new COSArray();
        FDFTemplate instance = new FDFTemplate(); // Ensure FDFTemplate is imported correctly
        instance.template.setItem(COSName.FIELDS, array);
        List<FDFField> fields = instance.getFields();
        Assertions.assertNotNull(fields);
        Assertions.assertTrue(fields.isEmpty());
    }
}