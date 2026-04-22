package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFField_getOptions_Test {

    private FDFField field = new FDFField(); // Assuming FDFField is the class containing getOptions method

    @Test
    public void getOptionsReturnsListOfStrings() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("Option 1"));
        array.add(new COSString("Option 2"));
        field.setCOSArray(COSName.OPT, array); // Assuming a method to set the COSArray for the field
        List<Object> result = field.getOptions();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.contains("Option 1"));
        Assertions.assertTrue(result.contains("Option 2"));
    }

    @Test
    public void getOptionsReturnsListOfFDFOptionElements() throws Exception {
        COSArray innerArray = new COSArray();
        innerArray.add(new COSString("Inner Option 1"));
        COSArray array = new COSArray();
        array.add(innerArray);
        field.setCOSArray(COSName.OPT, array); // Assuming a method to set the COSArray for the field
        List<Object> result = field.getOptions();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.get(0) instanceof FDFOptionElement);
    }

    @Test
    public void getOptionsReturnsNullWhenCOSArrayIsNull() throws Exception {
        List<Object> result = field.getOptions();
        Assertions.assertNull(result);
    }
}