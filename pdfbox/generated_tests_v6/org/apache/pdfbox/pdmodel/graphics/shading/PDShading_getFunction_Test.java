package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType1; // Assuming PDShadingType1 is a concrete implementation of PDShading
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShading_getFunction_Test {

    @Test
    public void happyPathGetFunction() throws IOException {
        PDShading instance = new PDShadingType1(); // Corrected to use a concrete implementation
        COSBase dictionaryFunctionObject = instance.getCOSObject().getDictionaryObject(COSName.FUNCTION);
        PDFunction function = PDFunction.create(dictionaryFunctionObject);
        Assertions.assertNotNull(function);
    }

    @Test
    public void functionNotAvailable() throws IOException {
        PDShading instance = new PDShadingType1(); // Corrected to use a concrete implementation
        PDFunction function = instance.getFunction();
        Assertions.assertNull(function);
    }

    @Test
    public void ioExceptionOnFunctionCreation() throws IOException {
        PDShading instance = new PDShadingType1(); // Corrected to use a concrete implementation
        Assertions.assertThrows(IOException.class, () -> PDFunction.create((COSBase) null));
        Assertions.assertThrows(IOException.class, () -> instance.getFunction());
    }
}