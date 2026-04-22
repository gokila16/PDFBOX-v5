package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_ofCOSNames_Test {

    @Test
    public void happyPathTest() throws Exception {
        List<String> strings = new ArrayList<>();
        strings.add("Filter1");
        strings.add("Filter2");
        COSArray retval = COSArray.ofCOSNames(strings);
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(2, retval.size());
        Assertions.assertEquals("Filter1", retval.get(0).getName());
        Assertions.assertEquals("Filter2", retval.get(1).getName());
    }

    @Test
    public void emptyListTest() throws Exception {
        List<String> strings = new ArrayList<>();
        COSArray retval = COSArray.ofCOSNames(strings);
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(0, retval.size());
    }

    @Test
    public void nullInputTest() throws Exception {
        List<String> strings = null;
        Assertions.assertThrows(NullPointerException.class, () -> COSArray.ofCOSNames(strings));
    }
}