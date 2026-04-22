package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDSeedValueCertificate_addKeyUsage_1_Test {

    // Assuming PDSeedValueCertificate is a concrete class that can be instantiated.
    // If it's abstract, a concrete subclass would be needed, but the plan implies direct instantiation.

    @Test
    void addKeyUsage_allOnes_doesNotThrowException() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        char digitalSignature = '1';
        char nonRepudiation = '1';
        char keyEncipherment = '1';
        char dataEncipherment = '1';
        char keyAgreement = '1';
        char keyCertSign = '1';
        char cRLSign = '1';
        char encipherOnly = '1';
        char decipherOnly = '1';

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.addKeyUsage(digitalSignature, nonRepudiation, keyEncipherment, dataEncipherment, keyAgreement, keyCertSign, cRLSign, encipherOnly, decipherOnly));
    }

    @Test
    void addKeyUsage_mixedValidChars_doesNotThrowException() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        char digitalSignature = '1';
        char nonRepudiation = '0';
        char keyEncipherment = 'X';
        char dataEncipherment = '1';
        char keyAgreement = '0';
        char keyCertSign = 'X';
        char cRLSign = '1';
        char encipherOnly = '0';
        char decipherOnly = 'X';

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.addKeyUsage(digitalSignature, nonRepudiation, keyEncipherment, dataEncipherment, keyAgreement, keyCertSign, cRLSign, encipherOnly, decipherOnly));
    }

    @Test
    void addKeyUsage_oneInvalidChar_throwsIllegalArgumentException() {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        char digitalSignature = 'A';
        char nonRepudiation = '0';
        char keyEncipherment = '0';
        char dataEncipherment = '0';
        char keyAgreement = '0';
        char keyCertSign = '0';
        char cRLSign = '0';
        char encipherOnly = '0';
        char decipherOnly = '0';

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addKeyUsage(digitalSignature, nonRepudiation, keyEncipherment, dataEncipherment, keyAgreement, keyCertSign, cRLSign, encipherOnly, decipherOnly));
    }

    @Test
    void addKeyUsage_allInvalidChars_throwsIllegalArgumentException() {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        char digitalSignature = 'A';
        char nonRepudiation = 'B';
        char keyEncipherment = 'C';
        char dataEncipherment = 'D';
        char keyAgreement = 'E';
        char keyCertSign = 'F';
        char cRLSign = 'G';
        char encipherOnly = 'H';
        char decipherOnly = 'I';

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addKeyUsage(digitalSignature, nonRepudiation, keyEncipherment, dataEncipherment, keyAgreement, keyCertSign, cRLSign, encipherOnly, decipherOnly));
    }
}