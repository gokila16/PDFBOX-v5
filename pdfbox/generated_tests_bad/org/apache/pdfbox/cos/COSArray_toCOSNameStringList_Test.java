package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.lang.ClassCastException;
import java.lang.NullPointerException;
import java.util.stream.Collectors;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;


public class COSArray_toCOSNameStringList_Test {

    // 1. toCOSNameStringList_emptyArray_returnsEmptyList
    @Test
    void toCOSNameStringList_emptyArray_returnsEmptyList() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray(); // Assuming COSArray has a default constructor.
        // Method calls
        List<String> result = cosArray.toCOSNameStringList();

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }
}