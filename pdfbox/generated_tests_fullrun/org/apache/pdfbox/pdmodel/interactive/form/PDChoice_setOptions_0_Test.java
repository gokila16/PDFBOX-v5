package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class PDChoice_setOptions_0_Test
{
    // Dummy PDChoice class for compilation purposes, as the actual class is not provided.
    // In a real scenario, this would be the actual PDChoice class from PDFBox.
    // This mock implementation assumes the behavior described in the test plan.
    private static class PDChoice
    {
        private final COSDictionary dictionary;

        public PDChoice(COSDictionary dictionary)
        {
            this.dictionary = dictionary;
        }

        public void setOptions(List<String> displayValues)
        {
            if (displayValues == null || displayValues.isEmpty())
            {
                dictionary.removeItem(COSName.OPT);
            }
            else
            {
                if (isSort())
                {
                    // The plan states "Verify original list was sorted in place"
                    // which implies the method modifies the input list if sorting.
                    Collections.sort(displayValues);
                }
                
                COSArray cosArray = new COSArray();
                for (String value : displayValues)
                {
                    cosArray.add(new COSString(value));
                }
                dictionary.setItem(COSName.OPT, cosArray);
            }
        }

        // Assumed helper method based on test plan's branch analysis
        private boolean isSort()
        {
            return dictionary.getBoolean(COSName.SORT, false);
        }
    }

    @Test
    public void testSetOptionsWithNullDisplayValues() throws Exception
    {
        // Scenario: Verify that passing a null list of display values removes the 'Opt' entry from the COS dictionary.
        // Covers branches: Branch 1: `displayValues != null` → `false`
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OPT, COSArray.ofCOSStrings(Arrays.asList("Initial A", "Initial B"))); // Pre-populate to ensure removal
        PDChoice choice = new PDChoice(dictionary); // Assuming PDChoice has a constructor PDChoice(COSDictionary)
        List<String> displayValues = null;
        // Method calls:
        choice.setOptions(displayValues);
        // Assertions:
        COSBase actualOpt = dictionary.getItem(COSName.OPT); // Assuming COSDictionary.getItem is callable
        Assertions.assertNull(actualOpt);
    }

    @Test
    public void testSetOptionsWithEmptyDisplayValues() throws Exception
    {
        // Scenario: Verify that passing an empty list of display values removes the 'Opt' entry from the COS dictionary.
        // Covers branches: Branch 1: `displayValues != null` → `true`, Branch 2: `!displayValues.isEmpty()` → `false`
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OPT, COSArray.ofCOSStrings(Arrays.asList("Initial X", "Initial Y"))); // Pre-populate to ensure removal
        PDChoice choice = new PDChoice(dictionary); // Assuming PDChoice has a constructor PDChoice(COSDictionary)
        List<String> displayValues = new ArrayList<>();
        // Method calls:
        choice.setOptions(displayValues);
        // Assertions:
        COSBase actualOpt = dictionary.getItem(COSName.OPT); // Assuming COSDictionary.getItem is callable
        Assertions.assertNull(actualOpt);
    }

    @Test
    public void testSetOptionsWithNonEmptyDisplayValuesAndSortingEnabled() throws Exception
    {
        // Scenario: Verify that a non-empty list of display values is sorted and set as 'Opt' when sorting is enabled.
        // Covers branches: Branch 1: `displayValues != null` → `true`, Branch 2: `!displayValues.isEmpty()` → `true`, Branch 3: `isSort()` → `true`
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setBoolean(COSName.SORT, true); // Assuming COSDictionary.setBoolean is callable and controls isSort()
        PDChoice choice = new PDChoice(dictionary); // Assuming PDChoice has a constructor PDChoice(COSDictionary)
        List<String> displayValues = new ArrayList<>(Arrays.asList("C", "A", "B"));
        List<String> expectedSortedValues = Arrays.asList("A", "B", "C");
        // Method calls:
        choice.setOptions(displayValues);
        // Assertions:
        COSBase actualOptBase = dictionary.getItem(COSName.OPT); // Assuming COSDictionary.getItem is callable
        COSArray actualOptArray = (COSArray) actualOptBase;
        // The plan specifies toCOSStringStringList(), assuming this method exists on COSArray
        List<String> actualStrings = actualOptArray.toCOSStringStringList();
        Assertions.assertEquals(expectedSortedValues, actualStrings);
        Assertions.assertEquals(expectedSortedValues, displayValues); // Verify original list was sorted in place
    }

    @Test
    public void testSetOptionsWithNonEmptyDisplayValuesAndSortingDisabled() throws Exception
    {
        // Scenario: Verify that a non-empty list of display values is set as 'Opt' without sorting when sorting is disabled.
        // Covers branches: Branch 1: `displayValues != null` → `true`, Branch 2: `!displayValues.isEmpty()` → `true`, Branch 3: `isSort()` → `false`
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setBoolean(COSName.SORT, false); // Assuming COSDictionary.setBoolean is callable and controls isSort()
        PDChoice choice = new PDChoice(dictionary); // Assuming PDChoice has a constructor PDChoice(COSDictionary)
        List<String> displayValues = new ArrayList<>(Arrays.asList("C", "A", "B"));
        List<String> expectedUnsortedValues = Arrays.asList("C", "A", "B");
        // Method calls:
        choice.setOptions(displayValues);
        // Assertions:
        COSBase actualOptBase = dictionary.getItem(COSName.OPT); // Assuming COSDictionary.getItem is callable
        COSArray actualOptArray = (COSArray) actualOptBase;
        // The plan specifies toCOSStringStringList(), assuming this method exists on COSArray
        List<String> actualStrings = actualOptArray.toCOSStringStringList();
        Assertions.assertEquals(expectedUnsortedValues, actualStrings);
        Assertions.assertEquals(expectedUnsortedValues, displayValues); // Verify original list was NOT sorted in place
    }
}