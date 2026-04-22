package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

class PDSeedValueCertificate_getSubjectDN_Test {

    private PDSeedValueCertificate pdSeedValueCertificate;

    @BeforeEach
    void setUp() {
        // Initialize with an empty COSDictionary
        pdSeedValueCertificate = new PDSeedValueCertificate(new COSDictionary());
    }

    @Test
    void testGetSubjectDN_WithValidSubjectDN() {
        // Arrange
        COSDictionary subjectDNItem1 = new COSDictionary();
        subjectDNItem1.setString(COSName.getPDFName("cn"), "John Doe");
        subjectDNItem1.setString(COSName.getPDFName("o"), "Doe Inc.");

        COSDictionary subjectDNItem2 = new COSDictionary();
        subjectDNItem2.setString(COSName.getPDFName("cn"), "Jane Smith");

        COSArray cosArray = new COSArray();
        cosArray.add(subjectDNItem1);
        cosArray.add(subjectDNItem2);

        // Assuming there's a method to set the SUBJECT_DN directly
        pdSeedValueCertificate.setSubjectDN(cosArray); // Hypothetical method

        // Act
        List<Map<String, String>> subjectDNList = pdSeedValueCertificate.getSubjectDN();

        // Assert
        assertEquals(2, subjectDNList.size(), "Expected two subject DN maps in the result.");

        Map<String, String> firstSubjectDN = subjectDNList.get(0);
        assertEquals("John Doe", firstSubjectDN.get("cn"), "The CN of the first subject DN should be 'John Doe'.");
        assertEquals("Doe Inc.", firstSubjectDN.get("o"), "The O of the first subject DN should be 'Doe Inc.'.");

        Map<String, String> secondSubjectDN = subjectDNList.get(1);
        assertEquals("Jane Smith", secondSubjectDN.get("cn"), "The CN of the second subject DN should be 'Jane Smith'.");
        assertNull(secondSubjectDN.get("o"), "The O of the second subject DN should be null.");
    }

    @Test
    void testGetSubjectDN_WithNullSubjectDN() {
        // Arrange
        // Assuming there's a method to set the SUBJECT_DN to null
        pdSeedValueCertificate.setSubjectDN(null); // Hypothetical method

        // Act
        List<Map<String, String>> subjectDNList = pdSeedValueCertificate.getSubjectDN();

        // Assert
        assertNull(subjectDNList, "Expected null when SUBJECT_DN is not present.");
    }
}