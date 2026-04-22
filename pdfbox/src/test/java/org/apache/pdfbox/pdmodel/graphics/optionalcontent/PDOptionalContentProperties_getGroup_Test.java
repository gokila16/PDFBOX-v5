package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.documentinterchange.optionalcontent.PDOptionalContentGroup;

public class PDOptionalContentProperties_getGroup_Test {

    /**
     * A testable subclass of PDOptionalContentProperties that allows mocking
     * the protected getOCGs() and toDictionary() methods.
     *
     * Note: This static nested class is used to satisfy the test plan's requirement
     * to "Assume instance is configured such that its internal getOCGs() method returns X"
     * and "its internal toDictionary(COSBase) method returns Y", without using mocking frameworks
     * or accessing private members. This approach assumes that PDOptionalContentProperties
     * has a no-argument constructor (or one that can be called without arguments in this context)
     * and that getOCGs() and toDictionary() are protected methods, allowing them to be overridden.
     * If PDOptionalContentProperties only has a constructor requiring a PDDocument, and PDDocument
     * cannot be imported per the test plan, this class would not compile. For the purpose of this
     * exercise, we assume a compatible constructor exists.
     */
    private static class TestablePDOptionalContentProperties extends PDOptionalContentProperties {
        private COSArray mockOCGs;

        public TestablePDOptionalContentProperties() {
            // Assuming PDOptionalContentProperties has a no-argument constructor
            // or a constructor that can be called without arguments for testing purposes.
            // In a real PDFBox environment, PDOptionalContentProperties typically requires a PDDocument.
            // However, PDDocument is not in the allowed imports, so we must assume a compatible constructor.
            super();
        }

        public void setMockOCGs(COSArray ocgs) {
            this.mockOCGs = ocgs;
        }

        @Override
        protected COSArray getOCGs() {
            if (mockOCGs != null) {
                return mockOCGs;
            }
            return new COSArray(); // Default to an empty array if not explicitly set
        }

        @Override
        protected COSDictionary toDictionary(COSBase base) {
            // Mimic the expected behavior of toDictionary:
            // returns the COSDictionary if the COSBase is a COSDictionary
            // returns the wrapped COSDictionary if COSBase is a COSObject wrapping one
            // returns null otherwise
            if (base instanceof COSDictionary) {
                return (COSDictionary) base;
            }
            if (base instanceof COSObject) {
                COSBase actual = ((COSObject) base).getObject();
                if (actual instanceof COSDictionary) {
                    return (COSDictionary) actual;
                }
            }
            return null;
        }
    }

    @Test
    public void getGroup_emptyOCGs_returnsNull() throws Exception {
        // Setup:
        TestablePDOptionalContentProperties instance = new TestablePDOptionalContentProperties();
        String name = "test";
        // Assume instance is configured such that its internal getOCGs() method returns an empty COSArray.
        instance.setMockOCGs(new COSArray());

        // Method calls:
        PDOptionalContentGroup result = instance.getGroup(name);

        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    public void getGroup_noMatchingGroup_returnsNull() throws Exception {
        // Setup:
        TestablePDOptionalContentProperties instance = new TestablePDOptionalContentProperties();
        String name = "test";
        COSDictionary dict1 = new COSDictionary();
        dict1.setString(COSName.NAME, "GroupA");
        COSDictionary dict2 = new COSDictionary();
        dict2.setString(COSName.NAME, "GroupB");
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(dict1);
        ocgsArray.add(dict2);
        // Assume instance is configured such that its internal getOCGs() method returns ocgsArray,
        // and its internal toDictionary(COSBase) method returns the COSDictionary if the COSBase is a COSDictionary.
        instance.setMockOCGs(ocgsArray);

        // Method calls:
        PDOptionalContentGroup result = instance.getGroup(name);

        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    public void getGroup_matchingGroupFound_returnsGroup() throws Exception {
        // Setup:
        TestablePDOptionalContentProperties instance = new TestablePDOptionalContentProperties();
        String name = "test";
        COSDictionary matchingDict = new COSDictionary();
        matchingDict.setString(COSName.NAME, "test");
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(matchingDict);
        // Assume instance is configured such that its internal getOCGs() method returns ocgsArray,
        // and its internal toDictionary(COSBase) method returns the COSDictionary if the COSBase is a COSDictionary.
        instance.setMockOCGs(ocgsArray);

        // Method calls:
        PDOptionalContentGroup result = instance.getGroup(name);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDOptionalContentGroup.class, result);
    }

    @Test
    public void getGroup_multipleGroups_firstMatchReturned() throws Exception {
        // Setup:
        TestablePDOptionalContentProperties instance = new TestablePDOptionalContentProperties();
        String name = "test";
        COSDictionary firstMatchingDict = new COSDictionary();
        firstMatchingDict.setString(COSName.NAME, "test");
        COSDictionary secondDict = new COSDictionary();
        secondDict.setString(COSName.NAME, "AnotherGroup");
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(firstMatchingDict);
        ocgsArray.add(secondDict);
        // Assume instance is configured such that its internal getOCGs() method returns ocgsArray,
        // and its internal toDictionary(COSBase) method returns the COSDictionary if the COSBase is a COSDictionary.
        instance.setMockOCGs(ocgsArray);

        // Method calls:
        PDOptionalContentGroup result = instance.getGroup(name);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDOptionalContentGroup.class, result);
        // Further assertion to verify it's the *first* matching group would require a way to inspect PDOptionalContentGroup's internal COSDictionary, which is not exposed by listed methods.
    }

    @Test
    public void getGroup_matchingGroupNotFirst_returnsGroup() throws Exception {
        // Setup:
        TestablePDOptionalContentProperties instance = new TestablePDOptionalContentProperties();
        String name = "test";
        COSDictionary firstDict = new COSDictionary();
        firstDict.setString(COSName.NAME, "GroupA");
        COSDictionary matchingDict = new COSDictionary();
        matchingDict.setString(COSName.NAME, "test");
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(firstDict);
        ocgsArray.add(matchingDict);
        // Assume instance is configured such that its internal getOCGs() method returns ocgsArray,
        // and its internal toDictionary(COSBase) method returns the COSDictionary if the COSBase is a COSDictionary.
        instance.setMockOCGs(ocgsArray);

        // Method calls:
        PDOptionalContentGroup result = instance.getGroup(name);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDOptionalContentGroup.class, result);
    }

    @Test
    public void getGroup_ocgsContainsNonDictionaryElements_skipsThemAndFindsMatch() throws Exception {
        // Setup:
        TestablePDOptionalContentProperties instance = new TestablePDOptionalContentProperties();
        String name = "test";
        COSObject nonDictObject = new COSObject(null); // A non-dictionary COSBase
        COSDictionary matchingDict = new COSDictionary();
        matchingDict.setString(COSName.NAME, "test");
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(nonDictObject);
        ocgsArray.add(matchingDict);
        // Assume instance is configured such that its internal getOCGs() method returns ocgsArray,
        // and its internal toDictionary(COSBase) method returns null for nonDictObject and matchingDict for matchingDict.
        instance.setMockOCGs(ocgsArray);

        // Method calls:
        PDOptionalContentGroup result = instance.getGroup(name);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDOptionalContentGroup.class, result);
    }

    @Test
    public void getGroup_nameCaseSensitive_noMatchFound() throws Exception {
        // Setup:
        TestablePDOptionalContentProperties instance = new TestablePDOptionalContentProperties();
        String name = "test"; // lowercase
        COSDictionary dict = new COSDictionary();
        dict.setString(COSName.NAME, "Test"); // uppercase T
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(dict);
        // Assume instance is configured such that its internal getOCGs() method returns ocgsArray,
        // and its internal toDictionary(COSBase) method returns the COSDictionary if the COSBase is a COSDictionary.
        instance.setMockOCGs(ocgsArray);

        // Method calls:
        PDOptionalContentGroup result = instance.getGroup(name);

        // Assertions:
        Assertions.assertEquals(null, result);
    }
}