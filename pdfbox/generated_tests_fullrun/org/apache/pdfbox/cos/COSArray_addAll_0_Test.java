package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.Collection;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_addAll_0_Test
{
    @Test
    void addAllModifiesArrayAndUpdatesState() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        ArrayList<COSBase> objectsToAdd = new ArrayList<>();
        COSInteger int1 = COSInteger.get(1);
        COSString string1 = new COSString("test");
        objectsToAdd.add(int1);
        objectsToAdd.add(string1);

        // Method calls:
        cosArray.addAll(objectsToAdd);

        // Assertions:
        Assertions.assertEquals(2, cosArray.size());
        Assertions.assertTrue(cosArray.indexOf(int1) != -1);
        Assertions.assertTrue(cosArray.indexOf(string1) != -1);
    }

    @Test
    void addAllWithEmptyCollectionDoesNotModifyArray() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        COSInteger initialInt = COSInteger.get(10);
        cosArray.add(initialInt);
        ArrayList<COSBase> emptyObjects = new ArrayList<>();

        // Method calls:
        cosArray.addAll(emptyObjects);

        // Assertions:
        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertTrue(cosArray.indexOf(initialInt) != -1);
    }

    @Test
    void addAllWithDuplicateElementsModifiesArrayAndUpdatesState() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        COSInteger int1 = COSInteger.get(1);
        cosArray.add(int1);
        ArrayList<COSBase> objectsToAdd = new ArrayList<>();
        objectsToAdd.add(int1); // Duplicate
        COSInteger int2 = COSInteger.get(2);
        objectsToAdd.add(int2); // New element

        // Method calls:
        cosArray.addAll(objectsToAdd);

        // Assertions:
        Assertions.assertEquals(3, cosArray.size());
        Assertions.assertEquals(int1, cosArray.get(0));
        Assertions.assertEquals(int1, cosArray.get(1));
        Assertions.assertEquals(int2, cosArray.get(2));
    }
}