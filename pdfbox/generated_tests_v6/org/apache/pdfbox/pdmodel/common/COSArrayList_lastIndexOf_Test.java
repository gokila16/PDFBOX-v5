package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;

public class COSArrayList_lastIndexOf_Test {

    @Test
    public void lastIndexOfHappyPath() throws Exception {
        List<Object> list = new ArrayList<>();
        list.add("first");
        list.add("second");
        list.add("third");
        list.add("second");
        int result = list.lastIndexOf("second");
        Assertions.assertEquals(3, result);
    }

    @Test
    public void lastIndexOfElementNotFound() throws Exception {
        List<Object> list = new ArrayList<>();
        list.add("first");
        list.add("second");
        list.add("third");
        int result = list.lastIndexOf("fourth");
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void lastIndexOfNullInput() throws Exception {
        List<Object> list = new ArrayList<>();
        list.add("first");
        list.add("second");
        Assertions.assertThrows(NullPointerException.class, () -> list.lastIndexOf((Object) null));
    }
}