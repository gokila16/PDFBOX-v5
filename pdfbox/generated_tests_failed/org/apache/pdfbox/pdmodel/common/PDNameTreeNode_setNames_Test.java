package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNameTreeNode_setNames_Test {

    @Test
    void setNamesWithNullMap() throws Exception {
        // Setup
        PDNameTreeNode<COSString> receiver = new PDNameTreeNode<COSString>(new COSDictionary()) {
            @Override
            protected COSString createObject(COSBase cosObject) {
                return (COSString) cosObject;
            }

            @Override
            protected boolean isValidObject(COSString object) {
                return true;
            }

            // Fix: Implement the abstract method createChildNode
            @Override
            protected PDNameTreeNode<COSString> createChildNode(COSDictionary dictionary) {
                // For this test, child node creation is not relevant, so a minimal implementation is sufficient.
                return null;
            }
        };

        // Method calls
        receiver.setNames((Map<String, COSString>) null);

        // Assertions
        Assertions.assertNull(receiver.getNames());
        // Fix: Replace receiver.getLimits() with access to the underlying dictionary
        COSDictionary cosDict = receiver.getCOSObject();
        COSArray limitsArray = cosDict.getCOSArray(COSName.LIMITS);
        Assertions.assertNull(limitsArray);
    }

    @Test
    void setNamesWithEmptyMap() throws Exception {
        // Setup
        PDNameTreeNode<COSString> receiver = new PDNameTreeNode<COSString>(new COSDictionary()) {
            @Override
            protected COSString createObject(COSBase cosObject) {
                return (COSString) cosObject;
            }

            @Override
            protected boolean isValidObject(COSString object) {
                return true;
            }

            // Fix: Implement the abstract method createChildNode
            @Override
            protected PDNameTreeNode<COSString> createChildNode(COSDictionary dictionary) {
                return null;
            }
        };
        Map<String, COSString> emptyMap = new HashMap<>();

        // Method calls
        receiver.setNames(emptyMap);

        // Assertions
        Map<String, COSString> namesMap = receiver.getNames();
        Assertions.assertNotNull(namesMap);
        Assertions.assertTrue(namesMap.isEmpty());
        
        // Fix: Replace receiver.getLimits() with access to the underlying dictionary
        COSDictionary cosDict = receiver.getCOSObject();
        COSArray limitsArray = cosDict.getCOSArray(COSName.LIMITS);
        Assertions.assertNotNull(limitsArray);
        // Assuming 'calculateLimits()' always ensures the array has at least two elements for limits,
        // checking elements at index 0 and 1 is sufficient.
        Assertions.assertNull(limitsArray.getObject(0));
        Assertions.assertNull(limitsArray.getObject(1));
    }

    @Test
    void setNamesWithPopulatedMapAndSortedKeys() throws Exception {
        // Setup
        PDNameTreeNode<COSString> receiver = new PDNameTreeNode<COSString>(new COSDictionary()) {
            @Override
            protected COSString createObject(COSBase cosObject) {
                return (COSString) cosObject;
            }

            @Override
            protected boolean isValidObject(COSString object) {
                return true;
            }

            // Fix: Implement the abstract method createChildNode
            @Override
            protected PDNameTreeNode<COSString> createChildNode(COSDictionary dictionary) {
                return null;
            }
        };
        Map<String, COSString> sortedMap = new HashMap<>();
        sortedMap.put("A", new COSString("ValueA"));
        sortedMap.put("B", new COSString("ValueB"));

        // Method calls
        receiver.setNames(sortedMap);

        // Assertions
        Map<String, COSString> namesMap = receiver.getNames();
        Assertions.assertNotNull(namesMap);
        Assertions.assertEquals(2, namesMap.size());
        Assertions.assertEquals(new COSString("ValueA"), namesMap.get("A"));
        Assertions.assertEquals(new COSString("ValueB"), namesMap.get("B"));
        
        // Fix: Replace receiver.getLimits() with access to the underlying dictionary
        COSDictionary cosDict = receiver.getCOSObject();
        COSArray limitsArray = cosDict.getCOSArray(COSName.LIMITS);
        Assertions.assertNotNull(limitsArray);
        // Assuming 'calculateLimits()' always ensures the array has at least two elements for limits,
        // checking elements at index 0 and 1 is sufficient.
        Assertions.assertEquals(new COSString("A"), limitsArray.getObject(0));
        Assertions.assertEquals(new COSString("B"), limitsArray.getObject(1));
    }

    @Test
    void setNamesWithPopulatedMapAndUnsortedKeys() throws Exception {
        // Setup
        PDNameTreeNode<COSString> receiver = new PDNameTreeNode<COSString>(new COSDictionary()) {
            @Override
            protected COSString createObject(COSBase cosObject) {
                return (COSString) cosObject;
            }

            @Override
            protected boolean isValidObject(COSString object) {
                return true;
            }

            // Fix: Implement the abstract method createChildNode
            @Override
            protected PDNameTreeNode<COSString> createChildNode(COSDictionary dictionary) {
                return null;
            }
        };
        Map<String, COSString> unsortedMap = new HashMap<>();
        unsortedMap.put("C", new COSString("ValueC"));
        unsortedMap.put("A", new COSString("ValueA"));
        unsortedMap.put("B", new COSString("ValueB"));

        // Method calls
        receiver.setNames(unsortedMap);

        // Assertions
        Map<String, COSString> namesMap = receiver.getNames();
        Assertions.assertNotNull(namesMap);
        Assertions.assertEquals(3, namesMap.size());
        Assertions.assertEquals(new COSString("ValueA"), namesMap.get("A"));
        Assertions.assertEquals(new COSString("ValueB"), namesMap.get("B"));
        Assertions.assertEquals(new COSString("ValueC"), namesMap.get("C"));
        
        // Fix: Replace receiver.getLimits() with access to the underlying dictionary
        COSDictionary cosDict = receiver.getCOSObject();
        COSArray limitsArray = cosDict.getCOSArray(COSName.LIMITS);
        Assertions.assertNotNull(limitsArray);
        // Assuming 'calculateLimits()' always ensures the array has at least two elements for limits,
        // checking elements at index 0 and 1 is sufficient.
        Assertions.assertEquals(new COSString("A"), limitsArray.getObject(0));
        Assertions.assertEquals(new COSString("C"), limitsArray.getObject(1));
    }
}