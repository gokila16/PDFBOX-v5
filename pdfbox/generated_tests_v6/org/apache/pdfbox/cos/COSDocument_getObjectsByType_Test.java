package org.apache.pdfbox.cos;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDocument_getObjectsByType_Test {

    @Test
    public void getObjectsByType_happyPath() throws Exception {
        COSName type1 = new COSName("Type1");
        COSName type2 = new COSName("Type2");
        List<COSObject> result = getObjectsByType(type1, type2);
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertTrue(result.stream().allMatch(obj -> obj.getObject().getType().equals(type1) || obj.getObject().getType().equals(type2)));
    }

    @Test
    public void getObjectsByType_edgeCase() throws Exception {
        COSName type1 = new COSName("NonExistentType1");
        COSName type2 = new COSName("NonExistentType2");
        List<COSObject> result = getObjectsByType(type1, type2);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void getObjectsByType_nullType1() throws Exception {
        COSName type2 = new COSName("Type2");
        Assertions.assertThrows(NullPointerException.class, () -> getObjectsByType((COSName) null, type2));
    }
}