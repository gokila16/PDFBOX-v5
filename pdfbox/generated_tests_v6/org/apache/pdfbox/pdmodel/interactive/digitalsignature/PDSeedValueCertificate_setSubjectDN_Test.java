package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_setSubjectDN_Test {

    @Test
    public void testSetSubjectDN_HappyPath() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        List<Map<String, String>> subjectDN = new ArrayList<>();
        Map<String, String> dnMap = new HashMap<>();
        dnMap.put("CN", "Common Name");
        dnMap.put("O", "Organization");
        subjectDN.add(dnMap);
        instance.setSubjectDN(subjectDN);
        COSDictionary cosDictionary = new COSDictionary();
        Assertions.assertNotNull(cosDictionary.getCOSArray(COSName.SUBJECT_DN));
    }

    @Test
    public void testSetSubjectDN_EmptyList() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        List<Map<String, String>> subjectDN = new ArrayList<>();
        instance.setSubjectDN(subjectDN);
        COSDictionary cosDictionary = new COSDictionary();
        Assertions.assertEquals(0, cosDictionary.getCOSArray(COSName.SUBJECT_DN).size());
    }

    @Test
    public void testSetSubjectDN_NullInput() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        List<Map<String, String>> subjectDN = null; // TODO: parameter could not be resolved
        Assertions.assertThrows(NullPointerException.class, () -> instance.setSubjectDN(subjectDN));
    }
}