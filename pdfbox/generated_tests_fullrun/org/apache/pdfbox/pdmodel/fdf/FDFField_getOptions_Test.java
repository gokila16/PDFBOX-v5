package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class FDFField_getOptions_Test
{
    // Assuming FDFField and FDFOptionElement classes are available in the classpath
    // as per the project structure and hard rule #5.

    @Test
    void getOptionsReturnsNullWhenNoOptionsArray() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFField field = new FDFField(dictionary);

        // Method calls:
        List<Object> result = field.getOptions();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getOptionsReturnsEmptyListWhenOptionsArrayIsEmpty() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray emptyArray = new COSArray();
        dictionary.setItem(COSName.OPT, emptyArray);
        FDFField field = new FDFField(dictionary);

        // Method calls:
        List<Object> result = field.getOptions();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    void getOptionsReturnsListOfStringsWhenAllElementsAreStrings() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray stringArray = new COSArray();
        stringArray.add(new COSString("Option1"));
        stringArray.add(new COSString("Option2"));
        dictionary.setItem(COSName.OPT, stringArray);
        FDFField field = new FDFField(dictionary);

        // Method calls:
        List<Object> result = field.getOptions();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertEquals("Option1", result.get(0));
        Assertions.assertEquals("Option2", result.get(1));
        Assertions.assertTrue(result.get(0) instanceof String);
        Assertions.assertTrue(result.get(1) instanceof String);
    }

    @Test
    void getOptionsReturnsListOfFDFOptionElementsWhenAllElementsAreArrays() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray optionElementArray1 = new COSArray();
        optionElementArray1.add(new COSString("Display1"));
        optionElementArray1.add(new COSString("Value1"));
        COSArray optionElementArray2 = new COSArray();
        optionElementArray2.add(new COSString("Display2"));
        optionElementArray2.add(new COSString("Value2"));
        COSArray parentArray = new COSArray();
        parentArray.add(optionElementArray1);
        parentArray.add(optionElementArray2);
        dictionary.setItem(COSName.OPT, parentArray);
        FDFField field = new FDFField(dictionary);

        // Method calls:
        List<Object> result = field.getOptions();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertTrue(result.get(0) instanceof FDFOptionElement);
        Assertions.assertTrue(result.get(1) instanceof FDFOptionElement);
    }

    @Test
    void getOptionsReturnsMixedListWhenElementsAreMixed() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray optionElementArray = new COSArray();
        optionElementArray.add(new COSString("Display"));
        optionElementArray.add(new COSString("Value"));
        COSArray parentArray = new COSArray();
        parentArray.add(new COSString("SimpleOption"));
        parentArray.add(optionElementArray);
        dictionary.setItem(COSName.OPT, parentArray);
        FDFField field = new FDFField(dictionary);

        // Method calls:
        List<Object> result = field.getOptions();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertEquals("SimpleOption", result.get(0));
        Assertions.assertTrue(result.get(0) instanceof String);
        Assertions.assertTrue(result.get(1) instanceof FDFOptionElement);
    }

    @Test
    void getOptionsThrowsClassCastExceptionWhenInvalidElementType() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray invalidArray = new COSArray();
        invalidArray.add(COSInteger.get(123));
        dictionary.setItem(COSName.OPT, invalidArray);
        FDFField field = new FDFField(dictionary);
        Executable executable = () -> field.getOptions();

        // Assertions:
        Assertions.assertThrows(ClassCastException.class, executable);
    }
}