package org.apache.pdfbox.pdmodel.fdf;

import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionJavaScript; // Added this import
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFJavaScript_setDoc_Test {

    @Test
    void setDocWithEmptyMap() throws Exception {
        // Setup
        FDFJavaScript instance = new FDFJavaScript();
        Map<String, PDActionJavaScript> map = new HashMap<>();

        // Method calls
        instance.setDoc(map);
        COSDictionary dictionary = instance.getCOSObject();
        COSBase docEntry = dictionary.getItem(COSName.DOC);

        // Assertions
        Assertions.assertNotNull(docEntry, "Doc entry should not be null");
        Assertions.assertTrue(docEntry instanceof COSArray, "Doc entry should be a COSArray");
        COSArray docArray = (COSArray) docEntry;
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> docArray.getObject(0), "Accessing index 0 of an empty COSArray should throw IndexOutOfBoundsException");
    }
}