package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDSeedValue_setDigestMethod_Test {

    @Test
    public void setDigestMethod_nullList_throwsNullPointerException() {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        // Method calls:
        assertThrows(NullPointerException.class, () -> instance.setDigestMethod((List<String>) null));
        // Assertions: (handled by assertThrows)
    }

    @Test
    public void setDigestMethod_emptyList_setsEmptyCOSArray() throws Exception {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        // Method calls:
        instance.setDigestMethod(digestMethod);
        // Assertions:
        // Assuming PDSeedValue implements COSObjectable and getCOSObject() returns the internal COSDictionary
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) dictionary.getItem(COSName.DIGEST_METHOD);
        assertNotNull(actualArray);
        assertTrue(actualArray.toCOSNameStringList().isEmpty());
    }

    @Test
    public void setDigestMethod_validSingleDigest_setsCorrectCOSArray() throws Exception {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        digestMethod.add("SHA256");
        // Method calls:
        instance.setDigestMethod(digestMethod);
        // Assertions:
        // Assuming PDSeedValue implements COSObjectable and getCOSObject() returns the internal COSDictionary
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) dictionary.getItem(COSName.DIGEST_METHOD);
        assertNotNull(actualArray);
        List<String> expectedNames = Arrays.asList("SHA256");
        assertEquals(expectedNames, actualArray.toCOSNameStringList());
    }

    @Test
    public void setDigestMethod_multipleValidDigests_setsCorrectCOSArray() throws Exception {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        digestMethod.add("SHA256");
        digestMethod.add("SHA512");
        digestMethod.add("RIPEMD160");
        // Method calls:
        instance.setDigestMethod(digestMethod);
        // Assertions:
        // Assuming PDSeedValue implements COSObjectable and getCOSObject() returns the internal COSDictionary
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) dictionary.getItem(COSName.DIGEST_METHOD);
        assertNotNull(actualArray);
        List<String> expectedNames = Arrays.asList("SHA256", "SHA512", "RIPEMD160");
        assertEquals(expectedNames, actualArray.toCOSNameStringList());
    }

    @Test
    public void setDigestMethod_invalidSingleDigest_throwsIllegalArgumentException() {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        digestMethod.add("INVALID_DIGEST");
        // Method calls:
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> instance.setDigestMethod(digestMethod));
        // Assertions:
        assertEquals("Specified digest INVALID_DIGEST isn't allowed.", thrown.getMessage());
    }

    @Test
    public void setDigestMethod_mixedValidAndInvalidDigests_throwsIllegalArgumentException() {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        digestMethod.add("SHA256");
        digestMethod.add("INVALID_DIGEST");
        digestMethod.add("SHA512");
        // Method calls:
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> instance.setDigestMethod(digestMethod));
        // Assertions:
        assertEquals("Specified digest INVALID_DIGEST isn't allowed.", thrown.getMessage());
    }

    @Test
    public void setDigestMethod_duplicateValidDigests_setsCorrectCOSArray() throws Exception {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        digestMethod.add("SHA256");
        digestMethod.add("SHA256");
        digestMethod.add("SHA512");
        // Method calls:
        instance.setDigestMethod(digestMethod);
        // Assertions:
        // Assuming PDSeedValue implements COSObjectable and getCOSObject() returns the internal COSDictionary
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) dictionary.getItem(COSName.DIGEST_METHOD);
        assertNotNull(actualArray);
        List<String> expectedNames = Arrays.asList("SHA256", "SHA256", "SHA512");
        assertEquals(expectedNames, actualArray.toCOSNameStringList());
    }
}