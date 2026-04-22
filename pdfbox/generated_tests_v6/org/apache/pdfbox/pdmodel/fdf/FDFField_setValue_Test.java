package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFField_setValue_Test {

    private FDFField field = new FDFField(); // Assuming FDFField is the class containing setValue method

    @Test
    public void testSetValueWithString() throws IOException {
        COSString cosString = new COSString("sample string");
        field.setValue("sample string");
        Assertions.assertEquals("sample string", field.getItem(COSName.V).getString());
    }

    @Test
    public void testSetValueWithListOfStrings() throws IOException {
        List<String> stringList = new ArrayList<>();
        stringList.add("string1");
        stringList.add("string2");
        COSArray cosArray = COSArray.ofCOSStrings(stringList);
        field.setValue(stringList);
        Assertions.assertEquals(2, ((COSArray) field.getItem(COSName.V)).size());
    }

    @Test
    public void testSetValueWithInvalidType() throws Exception {
        Assertions.assertThrows(IOException.class, () -> field.setValue(123));
    }
}