package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_ofCOSIntegers_Test {

    @Test
    public void happyPathTest() throws Exception {
        List<Integer> integerList = new ArrayList<>();
        integerList.add(1);
        integerList.add(2);
        integerList.add(3);
        COSArray retval = COSArray.ofCOSIntegers(integerList);
        Assertions.assertEquals(3, retval.size());
        Assertions.assertEquals(1, retval.get(0).intValue());
        Assertions.assertEquals(2, retval.get(1).intValue());
        Assertions.assertEquals(3, retval.get(2).intValue());
    }

    @Test
    public void emptyListTest() throws Exception {
        List<Integer> integerList = new ArrayList<>();
        COSArray retval = COSArray.ofCOSIntegers(integerList);
        Assertions.assertEquals(0, retval.size());
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> COSArray.ofCOSIntegers(null));
    }
}