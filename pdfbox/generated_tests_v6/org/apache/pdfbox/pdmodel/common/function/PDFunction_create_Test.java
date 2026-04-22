package org.apache.pdfbox.pdmodel.common.function;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFunction_create_Test {

    @Test
    public void testCreateFunctionType0() throws IOException {
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setEmbeddedInt(COSName.FUNCTION_TYPE, COSName.FUNCTION_TYPE, 0);
        PDFunction result = PDFunction.create(functionDictionary);
        Assertions.assertTrue(result instanceof PDFunctionType0);
    }

    @Test
    public void testCreateFunctionType2() throws IOException {
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setEmbeddedInt(COSName.FUNCTION_TYPE, COSName.FUNCTION_TYPE, 2);
        PDFunction result = PDFunction.create(functionDictionary);
        Assertions.assertTrue(result instanceof PDFunctionType2);
    }

    @Test
    public void testCreateFunctionWithInvalidType() throws Exception {
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setEmbeddedInt(COSName.FUNCTION_TYPE, COSName.FUNCTION_TYPE, 99); // Invalid type
        Assertions.assertThrows(IOException.class, () -> PDFunction.create(functionDictionary));
    }
}