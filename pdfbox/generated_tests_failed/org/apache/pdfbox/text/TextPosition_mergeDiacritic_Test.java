package org.apache.pdfbox.text;

import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix; // Added import for Matrix

public class TextPosition_mergeDiacritic_Test
{
    @Test
    void diacriticTooLong() throws Exception
    {
        // Scenario: Diacritic has more than one character, so the method returns early without modification.
        // Covers branches: Branch 1 (True)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0);
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "ab";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 12.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0);
        diacritic.setIndividualWidths(diacriticWidths);

        String initialUnicode = instance.getUnicode();
        float[] initialWidths = Arrays.copyOf(instance.getIndividualWidths(), instance.getIndividualWidths().length);
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(initialUnicode, instance.getUnicode(), "Unicode should not change");
        assertArrayEquals(initialWidths, instance.getIndividualWidths(), 0.0f, "Widths should not change");
    }

    @Test
    void emptyReceiverUnicode() throws Exception
    {
        // Scenario: Receiver TextPosition has an empty unicode string, causing the processing loop to not execute.
        // Covers branches: Branch 1 (False), Branch 2 (Body does not execute)
        // Setup:
        String instanceUnicode = "";
        float[] instanceWidths = new float[]{};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0);
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "a";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 12.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0);
        diacritic.setIndividualWidths(diacriticWidths);

        String initialUnicode = instance.getUnicode();
        float[] initialWidths = Arrays.copyOf(instance.getIndividualWidths(), instance.getIndividualWidths().length);
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(initialUnicode, instance.getUnicode(), "Unicode should not change");
        assertArrayEquals(initialWidths, instance.getIndividualWidths(), 0.0f, "Widths should not change");
    }

    @Test
    void widthsArrayShorterThanUnicode() throws Exception
    {
        // Scenario: Receiver's widths array is shorter than its unicode string, triggering a log message and breaking the loop.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes), Branch 3 (True)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // unicode length 3
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 12.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0);
        diacritic.setIndividualWidths(diacriticWidths);

        String initialUnicode = instance.getUnicode();
        float[] initialWidths = Arrays.copyOf(instance.getIndividualWidths(), instance.getIndividualWidths().length);
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(initialUnicode, instance.getUnicode(), "Unicode should not change");
        assertArrayEquals(initialWidths, instance.getIndividualWidths(), 0.0f, "Widths should not change");
    }

    @Test
    void diacriticOverlapsFirstCharAndPrevious() throws Exception
    {
        // Scenario: Diacritic overlaps the first character and conceptually "previous" (since i=0), leading to insertion at index 0.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes), Branch 3 (False), Branch 4 (True), Branch 5 (True)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // 'a': [10,15], 'b': [15,20], 'c': [20,25]
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 9.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // diacritic 'd': [9, 11]
        diacritic.setIndividualWidths(diacriticWidths);

        String expectedUnicode = "dabc";
        float[] expectedWidths = {2.0f, 5.0f, 5.0f, 5.0f};
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(expectedUnicode, instance.getUnicode(), "Diacritic should be inserted at index 0");
        assertArrayEquals(expectedWidths, instance.getIndividualWidths(), 0.0f, "Widths should be updated for index 0");
    }

    @Test
    void diacriticOverlapsMidCharPrevChar_percentage1GreaterEqualPercentage2() throws Exception
    {
        // Scenario: Diacritic overlaps a middle character and its previous, with greater or equal overlap with current, so it's inserted at current char's index.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes), Branch 3 (False), Branch 4 (True), Branch 5 (False), Branch 6 (True)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // 'a': [10,15], 'b': [15,20], 'c': [20,25]
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 14.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // diacritic 'd': [14, 16]
        diacritic.setIndividualWidths(diacriticWidths);

        String expectedUnicode = "adbc";
        float[] expectedWidths = {5.0f, 2.0f, 5.0f, 5.0f};
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(expectedUnicode, instance.getUnicode(), "Diacritic should be inserted at index 1");
        assertArrayEquals(expectedWidths, instance.getIndividualWidths(), 0.0f, "Widths should be updated for index 1");
    }

    @Test
    void diacriticOverlapsMidCharPrevChar_percentage1LessThanPercentage2() throws Exception
    {
        // Scenario: Diacritic overlaps a middle character and its previous, with greater overlap with previous, so it's inserted at previous char's index.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes), Branch 3 (False), Branch 4 (True), Branch 5 (False), Branch 6 (False)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // 'a': [10,15], 'b': [15,20], 'c': [20,25]
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{3.0f};
        TextPosition diacritic = new TextPosition(0, 13.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // diacritic 'd': [13, 16]
        diacritic.setIndividualWidths(diacriticWidths);

        String expectedUnicode = "dabc";
        float[] expectedWidths = {3.0f, 5.0f, 5.0f, 5.0f};
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(expectedUnicode, instance.getUnicode(), "Diacritic should be inserted at index 0");
        assertArrayEquals(expectedWidths, instance.getIndividualWidths(), 0.0f, "Widths should be updated for index 0");
    }

    @Test
    void diacriticCompletelyCoversChar() throws Exception
    {
        // Scenario: Diacritic starts before a character and extends beyond its end, completely covering it, leading to insertion at that character's index.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes), Branch 3 (False), Branch 4 (False), Branch 7 (True)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // 'a': [10,15], 'b': [15,20], 'c': [20,25]
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{7.0f};
        TextPosition diacritic = new TextPosition(0, 14.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // diacritic 'd': [14, 21]
        diacritic.setIndividualWidths(diacriticWidths);

        String expectedUnicode = "adbc";
        float[] expectedWidths = {5.0f, 7.0f, 5.0f, 5.0f};
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(expectedUnicode, instance.getUnicode(), "Diacritic should be inserted at index 1");
        assertArrayEquals(expectedWidths, instance.getIndividualWidths(), 0.0f, "Widths should be updated for index 1");
    }

    @Test
    void diacriticContainedByCharWidth() throws Exception
    {
        // Scenario: Diacritic is completely contained within a character's width, leading to insertion at that character's index.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes), Branch 3 (False), Branch 4 (False), Branch 7 (False), Branch 8 (True)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // 'a': [10,15], 'b': [15,20], 'c': [20,25]
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 16.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // diacritic 'd': [16, 18]
        diacritic.setIndividualWidths(diacriticWidths);

        String expectedUnicode = "adbc";
        float[] expectedWidths = {5.0f, 2.0f, 5.0f, 5.0f};
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(expectedUnicode, instance.getUnicode(), "Diacritic should be inserted at index 1");
        assertArrayEquals(expectedWidths, instance.getIndividualWidths(), 0.0f, "Widths should be updated for index 1");
    }

    @Test
    void diacriticAddedToEndOfLastChar() throws Exception
    {
        // Scenario: Diacritic does not meet earlier overlap conditions but is processed at the last character, leading to insertion before the last character.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes), Branch 3 (False), Branch 4 (False), Branch 7 (False), Branch 8 (False), Branch 9 (True)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // 'a': [10,15], 'b': [15,20], 'c': [20,25]
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 24.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // diacritic 'd': [24, 26]
        diacritic.setIndividualWidths(diacriticWidths);

        String expectedUnicode = "abdc";
        float[] expectedWidths = {5.0f, 5.0f, 2.0f, 5.0f};
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(expectedUnicode, instance.getUnicode(), "Diacritic should be inserted before the last character");
        assertArrayEquals(expectedWidths, instance.getIndividualWidths(), 0.0f, "Widths should be updated for index 2");
    }

    @Test
    void noOverlapDiacriticNotAdded() throws Exception
    {
        // Scenario: Diacritic does not overlap any character in a way that triggers any insertion condition, so no modification occurs.
        // Covers branches: Branch 1 (False), Branch 2 (Body executes, `!wasAdded` remains true until loop end), Branch 3 (False), Branch 4 (False), Branch 7 (False), Branch 8 (False), Branch 9 (False)
        // Setup:
        String instanceUnicode = "abc";
        float[] instanceWidths = new float[]{5.0f, 5.0f, 5.0f};
        TextPosition instance = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, instanceUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // 'a': [10,15], 'b': [15,20], 'c': [20,25]
        instance.setIndividualWidths(instanceWidths);

        String diacriticUnicode = "d";
        float[] diacriticWidths = new float[]{2.0f};
        TextPosition diacritic = new TextPosition(0, 30.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, diacriticUnicode, (int[]) null, (PDFont) null, 0.0f, 0); // diacritic 'd': [30, 32]
        diacritic.setIndividualWidths(diacriticWidths);

        String initialUnicode = instance.getUnicode();
        float[] initialWidths = Arrays.copyOf(instance.getIndividualWidths(), instance.getIndividualWidths().length);
        // Method calls:
        instance.mergeDiacritic(diacritic);
        // Assertions:
        assertEquals(initialUnicode, instance.getUnicode(), "Unicode should not change");
        assertArrayEquals(initialWidths, instance.getIndividualWidths(), 0.0f, "Widths should not change");
    }
}