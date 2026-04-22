package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDSeedValueCertificate_addOID_Test {

    // Assuming PDSeedValueCertificate is a class that extends PDSeedValue and has a COSDictionary
    // and the addOID method as described in the test plan.
    // For the purpose of this test, we need a minimal mock or a real implementation
    // that allows getCOSObject() to return a COSDictionary.
    // Since the prompt states "Do NOT recreate or redefine any production class",
    // I will assume PDSeedValueCertificate exists and behaves as expected for the tests.
    // If PDSeedValueCertificate is an abstract class or interface, a concrete implementation
    // would be needed, but the plan implies direct instantiation.
    // For compilation, a placeholder class might be needed if not available in the classpath.
    // However, the instruction is to output ONLY the raw Java source code for the test.

    // Placeholder for PDSeedValueCertificate if it's not in the classpath during compilation
    // In a real PDFBox project, this class would already exist.
    // If this were a standalone test, I'd need to provide a minimal implementation
    // like:
    /*
    public static class PDSeedValueCertificate {
        private COSDictionary dictionary;

        public PDSeedValueCertificate() {
            this.dictionary = new COSDictionary();
        }

        public COSDictionary getCOSObject() {
            return dictionary;
        }

        public void addOID(byte[] oid) {
            COSArray array = (COSArray) dictionary.getDictionaryObject(COSName.OID);
            if (array == null) {
                array = new COSArray();
                dictionary.setItem(COSName.OID, array);
            }
            array.add(new COSString(oid));
        }
    }
    */

    @Test
    void addOID_toEmptyDictionary_createsNewArrayAndAddsOID() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        byte[] oid = new byte[] { 1, 2, 3 };

        // Method calls:
        instance.addOID(oid);

        // Assertions:
        COSArray result = dictionary.getCOSArray(COSName.OID);
        assertNotNull(result);
        COSBase addedObject = result.getObject(0);
        assertNotNull(addedObject);
        assertTrue(addedObject instanceof COSString);
        COSString cosString = (COSString) addedObject;
        assertEquals(new COSString(oid).getString(), cosString.getString());
        // The original assertion assertNull(result.getObject(1)) caused IndexOutOfBoundsException.
        // We assert that accessing index 1 (which is out of bounds for an array with 1 element)
        // correctly throws an IndexOutOfBoundsException, confirming only one element was added.
        assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(1));
    }

    @Test
    void addOID_toExistingArray_addsOIDToExistingArray() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray existingArray = new COSArray();
        byte[] initialOidBytes = new byte[] { 10, 11 };
        existingArray.add(new COSString(initialOidBytes));
        dictionary.setItem(COSName.OID, existingArray);
        byte[] newOidBytes = new byte[] { 1, 2, 3 };

        // Method calls:
        instance.addOID(newOidBytes);

        // Assertions:
        COSArray result = dictionary.getCOSArray(COSName.OID);
        assertNotNull(result);
        assertSame(existingArray, result);
        COSBase firstObject = result.getObject(0);
        assertNotNull(firstObject);
        assertTrue(firstObject instanceof COSString);
        COSString firstCosString = (COSString) firstObject;
        assertEquals(new COSString(initialOidBytes).getString(), firstCosString.getString());
        COSBase secondObject = result.getObject(1);
        assertNotNull(secondObject);
        assertTrue(secondObject instanceof COSString);
        COSString secondCosString = (COSString) secondObject;
        assertEquals(new COSString(newOidBytes).getString(), secondCosString.getString());
        // The original assertion assertNull(result.getObject(2)) caused IndexOutOfBoundsException.
        // We assert that accessing index 2 (which is out of bounds for an array with 2 elements)
        // correctly throws an IndexOutOfBoundsException, confirming only two elements were added.
        assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(2));
    }

    @Test
    void addOID_withEmptyByteArray_addsEmptyCOSString() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        byte[] oid = new byte[0];

        // Method calls:
        instance.addOID(oid);

        // Assertions:
        COSArray result = dictionary.getCOSArray(COSName.OID);
        assertNotNull(result);
        COSBase addedObject = result.getObject(0);
        assertNotNull(addedObject);
        assertTrue(addedObject instanceof COSString);
        COSString cosString = (COSString) addedObject;
        assertEquals("", cosString.getString());
        // The original assertion assertNull(result.getObject(1)) caused IndexOutOfBoundsException.
        // We assert that accessing index 1 (which is out of bounds for an array with 1 element)
        // correctly throws an IndexOutOfBoundsException, confirming only one element was added.
        assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(1));
    }
}