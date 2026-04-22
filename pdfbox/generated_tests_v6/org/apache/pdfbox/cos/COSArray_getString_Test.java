package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_getString_Test {

    @Test
    void happyPathTest() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        objects.add(new COSString("Valid String"));
        COSArray arr = new COSArray(objects);
        Assertions.assertEquals("Valid String", arr.getString(0));
    }

    @Test
    void edgeCaseTest() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        objects.add(new COSString("Valid String"));
        COSArray arr = new COSArray(objects);
        Assertions.assertEquals("Default Value", arr.getString(1, "Default Value"));
    }

    @Test
    void nullValueTest() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        objects.add((COSObjectable) null);
        COSArray arr = new COSArray(objects);
        Assertions.assertEquals("Default Value", arr.getString(0, "Default Value"));
    }
}