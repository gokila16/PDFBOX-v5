package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNull;

public class COSArrayList_lastIndexOf_Test {

    @Test
    void lastIndexOfElementNotFound() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<COSBase>();
        COSInteger cosInteger1 = COSInteger.get(1L); // Corrected COSInteger constructor
        actualList.add(cosInteger1);
        COSString cosStringHello = new COSString("hello");
        actualList.add(cosStringHello);
        COSArray cosArray = new COSArray();
        cosArray.add(cosInteger1);
        cosArray.add(cosStringHello);
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        COSFloat searchFloat = new COSFloat(1.0f);
        // Method calls:
        int result = cosArrayList.lastIndexOf(searchFloat);
        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void lastIndexOfElementFoundOnce() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<COSBase>();
        COSInteger cosInteger1 = COSInteger.get(1L); // Corrected COSInteger constructor
        actualList.add(cosInteger1);
        COSString cosStringHello = new COSString("hello");
        actualList.add(cosStringHello);
        COSName cosName = COSName.getPDFName("Name"); // Corrected COSName constructor
        actualList.add(cosName);
        COSArray cosArray = new COSArray();
        cosArray.add(cosInteger1);
        cosArray.add(cosStringHello);
        cosArray.add(cosName);
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        COSString searchString = new COSString("hello");
        // Method calls:
        int result = cosArrayList.lastIndexOf(searchString);
        // Assertions:
        assertEquals(1, result);
    }

    @Test
    void lastIndexOfElementFoundMultipleTimes() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<COSBase>();
        COSInteger cosInteger1 = COSInteger.get(1L); // Corrected COSInteger constructor
        actualList.add(cosInteger1);
        COSString cosStringHello1 = new COSString("hello");
        actualList.add(cosStringHello1);
        COSName cosName = COSName.getPDFName("Name"); // Corrected COSName constructor
        actualList.add(cosName);
        COSString cosStringHello2 = new COSString("hello");
        actualList.add(cosStringHello2);
        COSArray cosArray = new COSArray();
        cosArray.add(cosInteger1);
        cosArray.add(cosStringHello1);
        cosArray.add(cosName);
        cosArray.add(cosStringHello2);
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        COSString searchString = new COSString("hello");
        // Method calls:
        int result = cosArrayList.lastIndexOf(searchString);
        // Assertions:
        assertEquals(3, result);
    }

    @Test
    void lastIndexOfNullElementFound() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<COSBase>();
        COSInteger cosInteger1 = COSInteger.get(1L); // Corrected COSInteger constructor
        actualList.add(cosInteger1);
        actualList.add((COSBase) null);
        COSName cosName = COSName.getPDFName("Name"); // Corrected COSName constructor
        actualList.add(cosName);
        actualList.add((COSBase) null);
        COSArray cosArray = new COSArray();
        cosArray.add(cosInteger1);
        cosArray.add(COSNull.NULL);
        cosArray.add(cosName);
        cosArray.add(COSNull.NULL);
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        Object searchNull = null;
        // Method calls:
        int result = cosArrayList.lastIndexOf(searchNull);
        // Assertions:
        assertEquals(3, result);
    }

    @Test
    void lastIndexOfNullElementNotFound() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<COSBase>();
        COSInteger cosInteger1 = COSInteger.get(1L); // Corrected COSInteger constructor
        actualList.add(cosInteger1);
        COSString cosStringHello = new COSString("hello");
        actualList.add(cosStringHello);
        COSArray cosArray = new COSArray();
        cosArray.add(cosInteger1);
        cosArray.add(cosStringHello);
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        Object searchNull = null;
        // Method calls:
        int result = cosArrayList.lastIndexOf(searchNull);
        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void lastIndexOfEmptyList() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<COSBase>();
        COSArray cosArray = new COSArray();
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        COSInteger searchInteger = COSInteger.get(1L); // Corrected COSInteger constructor
        // Method calls:
        int result = cosArrayList.lastIndexOf(searchInteger);
        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void lastIndexOfEmptyListForNull() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<COSBase>();
        COSArray cosArray = new COSArray();
        COSArrayList cosArrayList = new COSArrayList(actualList, cosArray);
        Object searchNull = null;
        // Method calls:
        int result = cosArrayList.lastIndexOf(searchNull);
        // Assertions:
        assertEquals(-1, result);
    }
}