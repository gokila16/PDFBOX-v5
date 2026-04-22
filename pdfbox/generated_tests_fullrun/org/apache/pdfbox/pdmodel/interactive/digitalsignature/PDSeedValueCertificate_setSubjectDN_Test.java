package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_setSubjectDN_Test {

    @Test
    void setSubjectDN_emptyList() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        List<Map<String, String>> arg = new ArrayList<>();
        Assertions.assertDoesNotThrow(() -> instance.setSubjectDN(arg));
    }

    @Test
    void setSubjectDN_listWithOneEmptyMap() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        List<Map<String, String>> arg = new ArrayList<>();
        Map<String, String> emptyMap = new HashMap<>();
        arg.add(emptyMap);
        Assertions.assertDoesNotThrow(() -> instance.setSubjectDN(arg));
    }

    @Test
    void setSubjectDN_listWithOneNonEmptyMap() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        List<Map<String, String>> arg = new ArrayList<>();
        Map<String, String> nonEmptyMap = new HashMap<>();
        nonEmptyMap.put("CN", "Test User");
        nonEmptyMap.put("O", "Test Org");
        arg.add(nonEmptyMap);
        Assertions.assertDoesNotThrow(() -> instance.setSubjectDN(arg));
    }

    @Test
    void setSubjectDN_listWithMultipleMixedMaps() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        List<Map<String, String>> arg = new ArrayList<>();
        Map<String, String> map1 = new HashMap<>();
        map1.put("CN", "User One");
        Map<String, String> map2 = new HashMap<>(); // Empty map
        Map<String, String> map3 = new HashMap<>();
        map3.put("OU", "Dept A");
        map3.put("C", "US");
        arg.add(map1);
        arg.add(map2);
        arg.add(map3);
        Assertions.assertDoesNotThrow(() -> instance.setSubjectDN(arg));
    }
}