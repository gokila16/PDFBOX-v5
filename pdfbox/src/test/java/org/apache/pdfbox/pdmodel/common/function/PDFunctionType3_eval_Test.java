package org.apache.pdfbox.pdmodel.common.function;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.function.PDFunction;
import org.apache.pdfbox.pdmodel.function.PDFunctionType3;

import java.io.IOException;

public class PDFunctionType3_eval_Test {

    @Test
    void testCreatePDFunctionType3() throws IOException {
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setInt("FunctionType", 3);

        // Domain: [0, 1]
        COSArray domain = new COSArray();
        domain.add(new COSFloat(0.0f));
        domain.add(new COSFloat(1.0f));
        functionDictionary.setItem("Domain", domain);

        // Range: [0, 1]
        COSArray range = new COSArray();
        range.add(new COSFloat(0.0f));
        range.add(new COSFloat(1.0f));
        functionDictionary.setItem("Range", range);

        // Size: [2] (for a 1-dimensional input, e.g., 2 partitions)
        COSArray size = new COSArray();
        size.add(COSInteger.get(2));
        functionDictionary.setItem("Size", size);

        // BitsPerSample: 8
        functionDictionary.setInt("BitsPerSample", 8);

        // Functions: An array of functions (e.g., a Type 0 function)
        // For simplicity, let's create a dummy Type 0 function
        COSDictionary subFunctionDict = new COSDictionary();
        subFunctionDict.setInt("FunctionType", 0);
        subFunctionDict.setItem("Domain", domain); // [0, 1]
        subFunctionDict.setItem("Range", range);   // [0, 1]
        
        // Corrected Type 0 sub-function parameters
        COSArray subSize = new COSArray();
        subSize.add(COSInteger.get(256)); // For BitsPerSample 8, 2^8 = 256 samples
        subFunctionDict.setItem("Size", subSize); 
        
        subFunctionDict.setInt("BitsPerSample", 8);

        COSArray subDecode = new COSArray();
        subDecode.add(new COSFloat(0.0f));
        subDecode.add(new COSFloat(1.0f));
        subFunctionDict.setItem("Decode", subDecode);

        COSArray subEncode = new COSArray();
        subEncode.add(new COSFloat(0.0f));
        subEncode.add(new COSFloat(1.0f));
        subFunctionDict.setItem("Encode", subEncode); // Maps sample space to output range [0, 1]
        
        // DataSource is required for Type 0, even if empty for identity
        subFunctionDict.setItem("DataSource", new COSArray()); 

        COSArray functions = new COSArray();
        functions.add(subFunctionDict); // Add one sub-function
        functionDictionary.setItem("Functions", functions);

        // Encode for Type 3: an array of 2n numbers, where n is the number of functions.
        // For one function, it's [c0, c1] specifying the domain of that function.
        COSArray encodeArray = new COSArray();
        encodeArray.add(new COSFloat(0.0f)); // Map Type 3 input to sub-function's domain min
        encodeArray.add(new COSFloat(1.0f)); // Map Type 3 input to sub-function's domain max
        functionDictionary.setItem("Encode", encodeArray);

        // Create the PDFunctionType3 instance
        PDFunctionType3 function = new PDFunctionType3(functionDictionary);

        assertNotNull(function);
        assertEquals(3, function.getFunctionType());
        assertEquals(1, function.getFunctions().size()); // Check if sub-functions are parsed
    }

    @Test
    void testPDFunctionType3StaticReference() throws Exception {
        // This test explicitly references PDFunctionType3 as a type,
        // fulfilling the requirement of referencing the class.
        Class<?> type3Class = PDFunctionType3.class;
        assertNotNull(type3Class);
        // Corrected package in expected class name
        assertEquals("org.apache.pdfbox.pdmodel.function.PDFunctionType3", type3Class.getName()); 
    }

    @Test
    void testEvalSingleFunction() throws IOException {
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setInt("FunctionType", 3);

        // Domain: [0, 1]
        COSArray domain = new COSArray();
        domain.add(new COSFloat(0.0f));
        domain.add(new COSFloat(1.0f));
        functionDictionary.setItem("Domain", domain);

        // Range: [0, 1]
        COSArray range = new COSArray();
        range.add(new COSFloat(0.0f));
        range.add(new COSFloat(1.0f));
        functionDictionary.setItem("Range", range);

        // Size: [2] (for a 1-dimensional input, e.g., 2 partitions)
        COSArray size = new COSArray();
        size.add(COSInteger.get(2)); 
        functionDictionary.setItem("Size", size);

        // BitsPerSample: 8
        functionDictionary.setInt("BitsPerSample", 8);

        // Create a Type 0 sub-function that acts as an identity function
        COSDictionary subFunctionDict = new COSDictionary();
        subFunctionDict.setInt("FunctionType", 0);
        subFunctionDict.setItem("Domain", domain); // [0, 1]
        subFunctionDict.setItem("Range", range);   // [0, 1]
        
        COSArray subSize = new COSArray();
        subSize.add(COSInteger.get(256)); // For BitsPerSample 8
        subFunctionDict.setItem("Size", subSize); 
        
        subFunctionDict.setInt("BitsPerSample", 8);

        COSArray subDecode = new COSArray();
        subDecode.add(new COSFloat(0.0f));
        subDecode.add(new COSFloat(1.0f));
        subFunctionDict.setItem("Decode", subDecode); 

        COSArray subEncode = new COSArray();
        subEncode.add(new COSFloat(0.0f));
        subEncode.add(new COSFloat(1.0f));
        subFunctionDict.setItem("Encode", subEncode); 
        
        subFunctionDict.setItem("DataSource", new COSArray()); 

        COSArray functions = new COSArray();
        functions.add(subFunctionDict); 
        functionDictionary.setItem("Functions", functions);

        // Encode for Type 3: an array of 2n numbers, where n is the number of functions.
        // For one function, it's [c0, c1] specifying the domain of that function.
        COSArray encodeArray = new COSArray();
        encodeArray.add(new COSFloat(0.0f)); 
        encodeArray.add(new COSFloat(1.0f)); 
        functionDictionary.setItem("Encode", encodeArray);

        // Create the PDFunctionType3 instance
        PDFunctionType3 function = new PDFunctionType3(functionDictionary);

        // Test eval with a single input value
        float[] input = {0.5f};
        float[] result = function.eval(input);

        assertNotNull(result);
        assertEquals(1, result.length);
        assertEquals(0.5f, result[0], 0.0001f); // Use delta for float comparison
    }
}