package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDSeedValueCertificate_setSubjectDN_Test {

    private PDSeedValueCertificate pdSeedValueCertificate;

    @BeforeEach
    void setUp() {
        pdSeedValueCertificate = new PDSeedValueCertificate();
    }

    @Test
    void testSetSubjectDN_withValidInput_shouldStoreCorrectSubjectDN() {
        // Arrange
        Map<String, String> subjectDNItem1 = new HashMap<>();
        subjectDNItem1.put("CN", "John Doe");
        subjectDNItem1.put("O", "Example Corp");

        Map<String, String> subjectDNItem2 = new HashMap<>();
        subjectDNItem2.put("CN", "Jane Smith");
        subjectDNItem2.put("O", "Another Corp");

        List<Map<String, String>> subjectDNList = new ArrayList<>();
        subjectDNList.add(subjectDNItem1);
        subjectDNList.add(subjectDNItem2);

        // Act
        pdSeedValueCertificate.setSubjectDN(subjectDNList);

        // Assert
        // Assuming that the setSubjectDN method updates a COSDictionary internally
        COSDictionary dictionary = pdSeedValueCertificate.getDictionary(); // Assuming this method exists
        COSArray subjectDNArray = (COSArray) dictionary.getDictionaryObject(COSName.SUBJECT_DN);
        assertEquals(2, subjectDNArray.size(), "The size of the SUBJECT_DN array should be 2.");

        COSDictionary firstSubjectDN = (COSDictionary) subjectDNArray.get(0);
        assertEquals("John Doe", firstSubjectDN.getString("CN"), "The CN of the first subject DN should be 'John Doe'.");
        assertEquals("Example Corp", firstSubjectDN.getString("O"), "The O of the first subject DN should be 'Example Corp'.");

        COSDictionary secondSubjectDN = (COSDictionary) subjectDNArray.get(1);
        assertEquals("Jane Smith", secondSubjectDN.getString("CN"), "The CN of the second subject DN should be 'Jane Smith'.");
        assertEquals("Another Corp", secondSubjectDN.getString("O"), "The O of the second subject DN should be 'Another Corp'.");
    }
}