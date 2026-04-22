package org.apache.pdfbox.cos;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSIncrement_exclude_Test {

    @Test
    void excludeValidCOSBaseTest() throws Exception {
        COSUpdateInfo updateInfo = new COSUpdateInfo(); // Assuming COSUpdateInfo is a valid class
        COSIncrement increment = new COSIncrement(updateInfo);
        COSObject cosObject = new COSObject(new COSBase()); // Assuming COSBase is a valid class
        COSArray cosArray = new COSArray();
        increment.exclude(cosObject, cosArray);
        Assertions.assertTrue(increment.excluded.contains(cosObject));
        Assertions.assertTrue(increment.excluded.contains(cosArray));
    }

    @Test
    void excludeNullCOSBaseTest() throws Exception {
        COSUpdateInfo updateInfo = new COSUpdateInfo(); // Assuming COSUpdateInfo is a valid class
        COSIncrement increment = new COSIncrement(updateInfo);
        increment.exclude((COSBase) null);
        Assertions.assertTrue(increment.excluded.isEmpty());
    }

    @Test
    void excludeMultipleCOSBaseTest() throws Exception {
        COSUpdateInfo updateInfo = new COSUpdateInfo(); // Assuming COSUpdateInfo is a valid class
        COSIncrement increment = new COSIncrement(updateInfo);
        increment.exclude(new COSObject(new COSBase()), new COSObject(new COSBase()), new COSArray());
        Assertions.assertEquals(3, increment.excluded.size());
    }
}