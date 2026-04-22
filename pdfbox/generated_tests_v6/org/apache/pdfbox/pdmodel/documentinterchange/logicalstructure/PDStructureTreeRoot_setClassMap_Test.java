package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.PDAttributeObject;
import org.apache.pdfbox.pdmodel.PDStructureTreeRoot;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDStructureTreeRoot_setClassMap_Test {

    @Test
    public void setClassMapWithValidPDAttributeObject() throws IOException, URISyntaxException {
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> arg = new HashMap<>();
        PDAttributeObject attributeObject = PDAttributeObject.create(new COSDictionary());
        arg.put("key1", attributeObject);
        instance.setClassMap(arg);
        Assertions.assertNotNull(instance.getCOSObject().getCOSDictionary(COSName.CLASS_MAP));
        Assertions.assertTrue(instance.getCOSObject().getCOSDictionary(COSName.CLASS_MAP).containsValue(attributeObject));
    }

    @Test
    public void setClassMapWithEmptyMap() throws IOException, URISyntaxException {
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> arg = new HashMap<>();
        instance.setClassMap(arg);
        Assertions.assertNull(instance.getCOSObject().getCOSDictionary(COSName.CLASS_MAP));
    }

    @Test
    public void setClassMapWithNull() throws Exception {
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setClassMap(null));
    }
}