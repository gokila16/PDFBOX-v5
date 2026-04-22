package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDStructureNode_getKids_Test {

    static class TestablePDStructureElement extends PDStructureNode {
        private COSDictionary mockDictionary;
        private Map<COSBase, Object> createObjectReturns = new HashMap<>();

        public TestablePDStructureElement(String type, COSDictionary dictionary) {
            super(dictionary);
            // setStructureType(type); // Fix 1: PDStructureNode does not have setStructureType. This method belongs to PDStructureElement.
            this.mockDictionary = dictionary;
        }

        @Override
        public COSDictionary getCOSObject() {
            return mockDictionary;
        }

        @Override
        protected Object createObject(COSBase cosBase) {
            return createObjectReturns.get(cosBase);
        }

        public void setCreateObjectReturn(COSBase cosBase, Object object) {
            createObjectReturns.put(cosBase, object);
        }
    }

    @Test
    void getKids_cosArrayWithMultipleValidKids_returnsListOfObjects() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSInteger kid1COS = COSInteger.get(1L); // Fix 2: Use static factory method COSInteger.get(long)
        COSInteger kid2COS = COSInteger.get(2L); // Fix 2: Use static factory method COSInteger.get(long)
        cosArray.add(kid1COS);
        cosArray.add(kid2COS);
        // The plan specifies COSDictionary.put(dictionary, COSName.K, cosArray);
        // However, COSDictionary in Apache PDFBox does not have a static 'put' method
        // that takes a COSDictionary instance as its first argument.
        // The correct way to put an item into a COSDictionary instance is using its instance method 'put'.
        dictionary.setItem(COSName.K, (COSBase) cosArray); // Fix 3: Use setItem instead of put
        PDStructureNode instance = new TestablePDStructureElement("Div", dictionary);
        TestablePDStructureElement testableInstance = (TestablePDStructureElement) instance;
        Object kid1Object = new Object();
        Object kid2Object = new Object();
        testableInstance.setCreateObjectReturn(kid1COS, kid1Object);
        testableInstance.setCreateObjectReturn(kid2COS, kid2Object);
        List<Object> expectedKids = new ArrayList<>();
        expectedKids.add(kid1Object);
        expectedKids.add(kid2Object);

        // Method calls:
        List<Object> actualKids = instance.getKids();

        // Assertions:
        Assertions.assertNotNull(actualKids);
        Assertions.assertEquals(2, actualKids.size());
        Assertions.assertTrue(actualKids.contains(kid1Object));
        Assertions.assertTrue(actualKids.contains(kid2Object));
        Assertions.assertEquals(expectedKids, actualKids);
    }

    @Test
    void getKids_emptyCosArray_returnsEmptyList() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        dictionary.setItem(COSName.K, (COSBase) cosArray); // Fix 3: Use setItem instead of put
        PDStructureNode instance = new TestablePDStructureElement("Div", dictionary);

        // Method calls:
        List<Object> actualKids = instance.getKids();

        // Assertions:
        Assertions.assertNotNull(actualKids);
        Assertions.assertTrue(actualKids.isEmpty());
    }

    @Test
    void getKids_cosArrayWithSomeNullKids_returnsListOfNonNullObjects() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSInteger kid1COS = COSInteger.get(1L); // Fix 2: Use static factory method COSInteger.get(long)
        COSInteger kid2COS = COSInteger.get(2L); // Fix 2: Use static factory method COSInteger.get(long)
        COSInteger kid3COS = COSInteger.get(3L); // Fix 2: Use static factory method COSInteger.get(long)
        cosArray.add(kid1COS);
        cosArray.add(kid2COS);
        cosArray.add(kid3COS);
        dictionary.setItem(COSName.K, (COSBase) cosArray); // Fix 3: Use setItem instead of put
        PDStructureNode instance = new TestablePDStructureElement("Div", dictionary);
        TestablePDStructureElement testableInstance = (TestablePDStructureElement) instance;
        Object kid1Object = new Object();
        // kid2COS will map to null
        Object kid3Object = new Object();
        testableInstance.setCreateObjectReturn(kid1COS, kid1Object);
        testableInstance.setCreateObjectReturn(kid2COS, (Object) null); // Explicitly set to null
        testableInstance.setCreateObjectReturn(kid3COS, kid3Object);
        List<Object> expectedKids = new ArrayList<>();
        expectedKids.add(kid1Object);
        expectedKids.add(kid3Object);

        // Method calls:
        List<Object> actualKids = instance.getKids();

        // Assertions:
        Assertions.assertNotNull(actualKids);
        Assertions.assertEquals(2, actualKids.size());
        Assertions.assertTrue(actualKids.contains(kid1Object));
        Assertions.assertFalse(actualKids.contains(null));
        Assertions.assertTrue(actualKids.contains(kid3Object));
        Assertions.assertEquals(expectedKids, actualKids);
    }

    @Test
    void getKids_singleCosBaseKid_returnsListOfOneObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSInteger kidCOS = COSInteger.get(10L); // Fix 2: Use static factory method COSInteger.get(long)
        dictionary.setItem(COSName.K, (COSBase) kidCOS); // Fix 3: Use setItem instead of put
        PDStructureNode instance = new TestablePDStructureElement("Div", dictionary);
        TestablePDStructureElement testableInstance = (TestablePDStructureElement) instance;
        Object kidObject = new Object();
        testableInstance.setCreateObjectReturn(kidCOS, kidObject);
        List<Object> expectedKids = new ArrayList<>();
        expectedKids.add(kidObject);

        // Method calls:
        List<Object> actualKids = instance.getKids();

        // Assertions:
        Assertions.assertNotNull(actualKids);
        Assertions.assertEquals(1, actualKids.size());
        Assertions.assertEquals(kidObject, actualKids.get(0));
        Assertions.assertEquals(expectedKids, actualKids);
    }

    @Test
    void getKids_singleCosBaseKidReturnsNull_returnsEmptyList() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSInteger kidCOS = COSInteger.get(20L); // Fix 2: Use static factory method COSInteger.get(long)
        dictionary.setItem(COSName.K, (COSBase) kidCOS); // Fix 3: Use setItem instead of put
        PDStructureNode instance = new TestablePDStructureElement("Div", dictionary);
        TestablePDStructureElement testableInstance = (TestablePDStructureElement) instance;
        testableInstance.setCreateObjectReturn(kidCOS, (Object) null); // Explicitly set to null

        // Method calls:
        List<Object> actualKids = instance.getKids();

        // Assertions:
        Assertions.assertNotNull(actualKids);
        Assertions.assertTrue(actualKids.isEmpty());
    }

    @Test
    void getKids_kEntryIsNull_returnsEmptyList() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.K, (COSBase) null); // Fix 3: Use setItem instead of put
        PDStructureNode instance = new TestablePDStructureElement("Div", dictionary);
        // createObject(null) will implicitly return null if not explicitly mapped, covering Branch 4

        // Method calls:
        List<Object> actualKids = instance.getKids();

        // Assertions:
        Assertions.assertNotNull(actualKids);
        Assertions.assertTrue(actualKids.isEmpty());
    }
}