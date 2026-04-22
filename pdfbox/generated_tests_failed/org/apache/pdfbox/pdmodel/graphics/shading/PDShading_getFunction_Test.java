package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType1;

public class PDShading_getFunction_Test
{
    @Test
    public void getFunction_functionInitiallyNull_functionFoundInDictionary_createsAndReturnsFunction() throws IOException
    {
        // Setup:
        PDShading instance = new PDShadingType1(new COSDictionary()); // Corrected: PDShading is abstract, use a concrete subclass
        COSDictionary shadingDict = instance.getCOSObject();
        COSDictionary functionDict = new COSDictionary(); // Assuming PDFunction.create can process an empty COSDictionary without throwing IOException.
        shadingDict.setItem(COSName.FUNCTION, functionDict);

        // Method calls:
        PDFunction firstCallResult = instance.getFunction();
        PDFunction secondCallResult = instance.getFunction();

        // Assertions:
        Assertions.assertNotNull(firstCallResult);
        Assertions.assertSame(firstCallResult, secondCallResult);
    }

    @Test
    public void getFunction_functionInitiallyNull_functionNotFoundInDictionary_returnsNull() throws IOException
    {
        // Setup:
        PDShading instance = new PDShadingType1(new COSDictionary()); // Corrected: PDShading is abstract, use a concrete subclass
        // Its internal dictionary is empty by default, so getDictionaryObject(COSName.FUNCTION) will return null.

        // Method calls:
        PDFunction result = instance.getFunction();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getFunction_functionAlreadySet_returnsExistingFunction() throws IOException
    {
        // Setup:
        PDShading instance = new PDShadingType1(new COSDictionary()); // Corrected: PDShading is abstract, use a concrete subclass
        COSDictionary functionDict = new COSDictionary(); // Assuming PDFunction.create can process an empty COSDictionary without throwing IOException.
        PDFunction preSetFunction = PDFunction.create(functionDict);
        instance.setFunction(preSetFunction);

        // Method calls:
        PDFunction result = instance.getFunction();

        // Assertions:
        Assertions.assertSame(preSetFunction, result);
    }

    @Test
    public void getFunction_functionInitiallyNull_createThrowsIOException() throws Exception
    {
        // Setup:
        PDShading instance = new PDShadingType1(new COSDictionary()); // Corrected: PDShading is abstract, use a concrete subclass
        COSDictionary shadingDict = instance.getCOSObject();
        COSArray invalidFunctionObject = new COSArray(); // An COSArray is a COSBase but is an invalid input for PDFunction.create, causing an IOException.
        shadingDict.setItem(COSName.FUNCTION, invalidFunctionObject);

        // Method calls:
        Executable executable = () -> instance.getFunction();

        // Assertions:
        Assertions.assertThrows(IOException.class, executable);
    }
}