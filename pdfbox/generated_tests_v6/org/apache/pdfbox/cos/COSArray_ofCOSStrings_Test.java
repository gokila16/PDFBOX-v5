package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_ofCOSStrings_Test {

    @Test
    public void happyPathTest() throws Exception {
        List<String> strings = new ArrayList<>(List.of("string1", "string2", "string3"));
        COSArray retval = COSArray.ofCOSStrings(strings);
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(3, retval.size());
        Assertions.assertEquals("string1", ((COSString) retval.get(0)).getString());
        Assertions.assertEquals("string2", ((COSString) retval.get(1)).getString());
        Assertions.assertEquals("string3", ((COSString) retval.get(2)).getString());
    }

    @Test
    public void emptyListTest() throws Exception {
        List<String> strings = new ArrayList<>();
        COSArray retval = COSArray.ofCOSStrings(strings);
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(0, retval.size());
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> COSArray.ofCOSStrings((List<String>) null));
    }
}