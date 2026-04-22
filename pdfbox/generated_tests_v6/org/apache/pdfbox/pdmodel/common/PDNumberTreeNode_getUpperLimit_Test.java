package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNumberTreeNode_getUpperLimit_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSArray arr = new COSArray();
        arr.add(new COSInteger(1L, false));
        arr.add(new COSInteger(10L, false));
        Integer retval = arr.getInt(1);
        Assertions.assertEquals(10, retval);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        COSArray arr = new COSArray();
        Integer retval = arr.getInt(1);
        Assertions.assertNull(retval);
    }

    @Test
    public void nullArrayTest() throws Exception {
        COSArray arr = null;
        Assertions.assertThrows(NullPointerException.class, () -> {
            Integer value = arr.getInt(1);
        });
    }
}