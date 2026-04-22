package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class PDSeedValue_setDigestMethod_Test
{
    // Assuming PDSeedValue is a class that wraps a COSDictionary
    // and has a method getCOSObject() that returns the underlying COSDictionary (or COSBase)
    // and has a setDigestMethod(List<String>) method.
    // Also assuming COSDictionary.getItem() and COSArray.toCOSNameStringList() exist.

    // To make this compilable without the actual PDSeedValue class,
    // we need a minimal mock/stub for PDSeedValue and its dependencies.
    // However, the hard rules state: "Do NOT recreate or redefine any production class."
    // This implies that the actual PDSeedValue class (and its dependencies like COSDictionary, COSArray)
    // are available on the classpath during compilation.
    // Therefore, I will write the test assuming these classes exist and behave as described.

    @Test
    void setDigestMethod_validDigests_setsItemInDictionary() throws Exception
    {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        digestMethod.add("SHA256");
        digestMethod.add("SHA512");

        // Method calls:
        instance.setDigestMethod(digestMethod);
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) dictionary.getItem(COSName.DIGEST_METHOD);
        List<String> actualDigests = actualArray.toCOSNameStringList();

        // Assertions:
        Assertions.assertNotNull(actualArray);
        Assertions.assertEquals(2, actualDigests.size());
        Assertions.assertTrue(actualDigests.contains("SHA256"));
        Assertions.assertTrue(actualDigests.contains("SHA512"));
    }

    @Test
    void setDigestMethod_emptyList_setsEmptyArrayInDictionary() throws Exception
    {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();

        // Method calls:
        instance.setDigestMethod(digestMethod);
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) dictionary.getItem(COSName.DIGEST_METHOD);
        List<String> actualDigests = actualArray.toCOSNameStringList();

        // Assertions:
        Assertions.assertNotNull(actualArray);
        Assertions.assertTrue(actualDigests.isEmpty());
    }

    @Test
    void setDigestMethod_invalidDigest_throwsIllegalArgumentException()
    {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        digestMethod.add("SHA256");
        digestMethod.add("INVALID_DIGEST");

        // Method calls:
        Executable executable = () -> instance.setDigestMethod(digestMethod);

        // Assertions:
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, executable);
        Assertions.assertTrue(thrown.getMessage().contains("INVALID_DIGEST isn't allowed."));
    }

    @Test
    void setDigestMethod_nullList_throwsNullPointerException()
    {
        // Setup:
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = null;

        // Method calls:
        Executable executable = () -> instance.setDigestMethod(digestMethod);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, executable);
    }
}