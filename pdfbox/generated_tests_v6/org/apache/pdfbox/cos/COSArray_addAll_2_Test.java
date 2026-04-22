package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;

import org.junit.jupiter.api.Test; // Added this import
import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_addAll_2_Test // Changed class name from COSArray_addAll_2_Test to COSArray_addAll_2_Test
{
    @Test
    void addAllAtValidIndices() throws Exception
    {
        // Setup
        COSArray initialArray = new COSArray();
        COSBase int1 = COSInteger.get(1L); // Corrected method call
        initialArray.add(int1);
        COSBase int2 = COSInteger.get(2L); // Corrected method call
        initialArray.add(int2);
        COSBase int3 = COSInteger.get(3L); // Corrected method call
        initialArray.add(int3);

        Collection<COSBase> toAddBeginning = new ArrayList<>();
        COSBase int10 = COSInteger.get(10L); // Corrected method call
        toAddBeginning.add(int10);
        COSBase int11 = COSInteger.get(11L); // Corrected method call
        toAddBeginning.add(int11);

        // The original plan truncated the setup for toAddMiddle.
        // Completing it to make the test compilable and functional as per scenario.
        Collection<COSBase> toAddMiddle = new ArrayList<>();
        COSBase int20 = COSInteger.get(20L); // Corrected method call
        toAddMiddle.add(int20);
        COSBase int21 = COSInteger.get(21L); // Corrected method call
        toAddMiddle.add(int21);

        // Adding setup for toAddEnd as implied by the scenario description.
        Collection<COSBase> toAddEnd = new ArrayList<>();
        COSBase int30 = COSInteger.get(30L); // Corrected method call
        toAddEnd.add(int30);
        COSBase int31 = COSInteger.get(31L); // Corrected method call
        toAddEnd.add(int31);

        // Test adding to beginning
        COSArray arrayForBeginning = new COSArray();
        arrayForBeginning.add(int1);
        arrayForBeginning.add(int2);
        arrayForBeginning.add(int3);
        arrayForBeginning.addAll(0, toAddBeginning);

        List<COSBase> expectedBeginning = new ArrayList<>();
        expectedBeginning.add(int10);
        expectedBeginning.add(int11);
        expectedBeginning.add(int1);
        expectedBeginning.add(int2);
        expectedBeginning.add(int3);

        int expectedBeginningSize = expectedBeginning.size();
        int actualBeginningSize = arrayForBeginning.size();
        assertEquals(expectedBeginningSize, actualBeginningSize, "Array size after adding to beginning should match expected.");
        for (int i = 0; i < expectedBeginning.size(); i++)
        {
            COSBase expectedElement = expectedBeginning.get(i);
            COSBase actualElement = arrayForBeginning.get(i);
            assertEquals(expectedElement, actualElement, "Element at index " + i + " after adding to beginning should match expected.");
        }

        // Test adding to middle
        COSArray arrayForMiddle = new COSArray();
        arrayForMiddle.add(int1);
        arrayForMiddle.add(int2);
        arrayForMiddle.add(int3);
        arrayForMiddle.addAll(1, toAddMiddle); // Insert at index 1

        List<COSBase> expectedMiddle = new ArrayList<>();
        expectedMiddle.add(int1);
        expectedMiddle.add(int20);
        expectedMiddle.add(int21);
        expectedMiddle.add(int2);
        expectedMiddle.add(int3);

        int expectedMiddleSize = expectedMiddle.size();
        int actualMiddleSize = arrayForMiddle.size();
        assertEquals(expectedMiddleSize, actualMiddleSize, "Array size after adding to middle should match expected.");
        for (int i = 0; i < expectedMiddle.size(); i++)
        {
            COSBase expectedElement = expectedMiddle.get(i);
            COSBase actualElement = arrayForMiddle.get(i);
            assertEquals(expectedElement, actualElement, "Element at index " + i + " after adding to middle should match expected.");
        }

        // Test adding to end
        COSArray arrayForEnd = new COSArray();
        arrayForEnd.add(int1);
        arrayForEnd.add(int2);
        arrayForEnd.add(int3);
        int arrayForEndInitialSize = arrayForEnd.size();
        arrayForEnd.addAll(arrayForEndInitialSize, toAddEnd); // Insert at the end

        List<COSBase> expectedEnd = new ArrayList<>();
        expectedEnd.add(int1);
        expectedEnd.add(int2);
        expectedEnd.add(int3);
        expectedEnd.add(int30);
        expectedEnd.add(int31);

        int expectedEndSize = expectedEnd.size();
        int actualEndSize = arrayForEnd.size();
        assertEquals(expectedEndSize, actualEndSize, "Array size after adding to end should match expected.");
        for (int i = 0; i < expectedEnd.size(); i++)
        {
            COSBase expectedElement = expectedEnd.get(i);
            COSBase actualElement = arrayForEnd.get(i);
            assertEquals(expectedElement, actualElement, "Element at index " + i + " after adding to end should match expected.");
        }
    }
}