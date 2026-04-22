package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName; // Added import for COSName
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDOptionalContentProperties_getOptionalContentGroups_Test {

    @Test
    public void testEmptyOptionalContentGroups() throws Exception {
        // Setup:
        COSDictionary propertiesDict = new COSDictionary();
        COSArray emptyCosArray = new COSArray();
        propertiesDict.setItem(COSName.OCGS, emptyCosArray); // Set the OCGs array in the dictionary
        
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        // Method calls:
        Collection<PDOptionalContentGroup> result = instance.getOptionalContentGroups();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }

    @Test
    public void testSingleValidOptionalContentGroup() throws Exception {
        // Setup:
        COSDictionary mockDictionary = new COSDictionary(); // This represents the OCG dictionary
        // The PDOptionalContentGroup constructor expects a /Type entry, which was missing.
        mockDictionary.setItem(COSName.TYPE, COSName.OCG); 
        
        COSDictionary propertiesDict = new COSDictionary(); // The dictionary wrapped by PDOptionalContentProperties
        COSArray singleCosArray = new COSArray();
        singleCosArray.add(mockDictionary); // Add the OCG dictionary to the array
        propertiesDict.setItem(COSName.OCGS, singleCosArray); // Set the OCGs array in the properties dictionary
        
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        // Method calls:
        Collection<PDOptionalContentGroup> result = instance.getOptionalContentGroups();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
    }

    @Test
    public void testMultipleValidOptionalContentGroups() throws Exception {
        // Setup:
        COSDictionary mockDictionary1 = new COSDictionary();
        // The PDOptionalContentGroup constructor expects a /Type entry, which was missing.
        mockDictionary1.setItem(COSName.TYPE, COSName.OCG); 
        COSDictionary mockDictionary2 = new COSDictionary();
        // The PDOptionalContentGroup constructor expects a /Type entry, which was missing.
        mockDictionary2.setItem(COSName.TYPE, COSName.OCG); 
        
        COSDictionary propertiesDict = new COSDictionary();
        COSArray multipleCosArray = new COSArray();
        multipleCosArray.add(mockDictionary1);
        multipleCosArray.add(mockDictionary2);
        propertiesDict.setItem(COSName.OCGS, multipleCosArray);
        
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        // Method calls:
        Collection<PDOptionalContentGroup> result = instance.getOptionalContentGroups();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
    }

    @Test
    public void testOptionalContentGroupWithNullDictionaryConversion() throws Exception {
        // Setup:
        // Use a COSArray as a COSBase that cannot be converted to a COSDictionary by the actual toDictionary method.
        COSArray nonDictionaryBase = new COSArray(); // A COSArray is a COSBase, but not a COSDictionary
        
        COSDictionary propertiesDict = new COSDictionary();
        COSArray singleCosArray = new COSArray();
        singleCosArray.add(nonDictionaryBase); // Add the COSArray to the OCGs array
        propertiesDict.setItem(COSName.OCGS, singleCosArray);
        
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        // Method calls:
        Collection<PDOptionalContentGroup> result = instance.getOptionalContentGroups();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }

    @Test
    public void testMixedOptionalContentGroups() throws Exception {
        // Setup:
        COSDictionary validDictionary = new COSDictionary();
        // The PDOptionalContentGroup constructor expects a /Type entry, which was missing.
        validDictionary.setItem(COSName.TYPE, COSName.OCG); 
        // Use a COSArray as a COSBase that cannot be converted to a COSDictionary by the actual toDictionary method.
        COSArray invalidBase = new COSArray(); 
        
        COSDictionary propertiesDict = new COSDictionary();
        COSArray mixedCosArray = new COSArray();
        mixedCosArray.add(validDictionary);
        mixedCosArray.add(invalidBase);
        propertiesDict.setItem(COSName.OCGS, mixedCosArray);
        
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        // Method calls:
        Collection<PDOptionalContentGroup> result = instance.getOptionalContentGroups();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
    }
}