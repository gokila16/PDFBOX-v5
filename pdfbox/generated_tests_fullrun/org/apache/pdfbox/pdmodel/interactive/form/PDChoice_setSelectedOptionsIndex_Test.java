package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDChoice_setSelectedOptionsIndex_Test {

    private static class TestPDChoice extends PDChoice {
        private final boolean multiSelectOverride;

        public TestPDChoice(COSDictionary dictionary, boolean multiSelect) {
            // Fix for line 24: The PDChoice constructor requires a PDAcroForm object and potentially a PDNonTerminalField.
            // The available constructors are:
            // 1. PDChoice(PDAcroForm acroForm)
            // 2. PDChoice(PDAcroForm acroForm, COSDictionary field, PDNonTerminalField parent)
            // To pass the 'dictionary' parameter, we must use the second constructor.
            // We pass null for PDAcroForm and PDNonTerminalField as they are not relevant for this test.
            super((PDAcroForm) null, dictionary, (PDNonTerminalField) null);
            this.multiSelectOverride = multiSelect;
        }

        @Override
        public boolean isMultiSelect() {
            return multiSelectOverride;
        }

        // Implement abstract methods from PDField and PDChoice with minimal defaults

        // Fix for line 22: TestPDChoice must implement the abstract method constructAppearances()
        @Override
        public void constructAppearances() throws IOException { /* no-op */ }

        @Override
        public String getFieldType() { return "Test"; }
        @Override
        public String getPartialName() { return "Test"; }
        @Override
        public String getFullyQualifiedName() { return "Test"; }

        // Fix for line 43: getValue() in PDChoice returns List<String>, not String.
        @Override
        public List<String> getValue() { return Collections.emptyList(); }

        // Fix for line 42: setValue() in PDChoice takes List<String>, not String.
        @Override
        public void setValue(List<String> value) { /* no-op */ }

        // The following methods were removed because they caused "method does not override or implement a method from a supertype"
        // errors (lines 54, 56, 66, 68) or "cannot find symbol" errors (lines 59, 61 for PDFieldAdditionalActions).
        // This indicates they are either not abstract methods in the superclass that need overriding,
        // or their signatures were incorrect and cannot be fixed under the given constraints (e.g., due to missing imports).
        // By removing them, TestPDChoice relies on the superclass's implementation or correctly becomes concrete
        // by only implementing the truly abstract methods.
        // Removed: getAlternateFieldName(), setAlternateFieldName(), getMappingName(), setMappingName(),
        // getRichText(), setRichText(), getActions(), setActions(), getOptions(), setOptions(),
        // getSelectedOptions(), setSelectedOptions()
    }

    @Test
    public void setSelectedOptionsIndex_nullValues_removesItem() throws IOException {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDChoice pdChoice = new TestPDChoice(cosDictionary, true);
        // Pre-populate the dictionary to ensure removeItem has an effect
        COSArray initialArray = COSArray.ofCOSIntegers(Arrays.asList(1, 2));
        cosDictionary.setItem(COSName.I, initialArray);
        List<Integer> values = null;

        // Method calls:
        pdChoice.setSelectedOptionsIndex(values);

        // Assertions:
        COSBase result = cosDictionary.getItem(COSName.I);
        Assertions.assertNull(result);
    }

    @Test
    public void setSelectedOptionsIndex_emptyValues_removesItem() throws IOException {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDChoice pdChoice = new TestPDChoice(cosDictionary, true);
        // Pre-populate the dictionary to ensure removeItem has an effect
        COSArray initialArray = COSArray.ofCOSIntegers(Arrays.asList(1, 2));
        cosDictionary.setItem(COSName.I, initialArray);
        List<Integer> values = Collections.emptyList();

        // Method calls:
        pdChoice.setSelectedOptionsIndex(values);

        // Assertions:
        COSBase result = cosDictionary.getItem(COSName.I);
        Assertions.assertNull(result);
    }

    @Test
    public void setSelectedOptionsIndex_nonEmptyValues_singleSelectField_throwsException() throws IOException {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        // Configure TestPDChoice for single-select (isMultiSelect() returns false).
        PDChoice pdChoice = new TestPDChoice(cosDictionary, false);
        List<Integer> values = Arrays.asList(1, 2);

        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdChoice.setSelectedOptionsIndex(values));

        // Assertions:
        // Ensure no item was set in the dictionary
        COSBase result = cosDictionary.getItem(COSName.I);
        Assertions.assertNull(result);
    }

    @Test
    public void setSelectedOptionsIndex_nonEmptyValues_multiSelectField_setsItem() throws IOException {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        // Configure TestPDChoice for multi-select (isMultiSelect() returns true).
        PDChoice pdChoice = new TestPDChoice(cosDictionary, true);
        List<Integer> values = Arrays.asList(1, 2, 3);

        // Method calls:
        pdChoice.setSelectedOptionsIndex(values);

        // Assertions:
        COSBase result = cosDictionary.getItem(COSName.I);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSArray);
        COSArray cosArray = (COSArray) result;
        // Verify the content of the COSArray using a method from DEPENDENCY SIGNATURES
        List<Integer> actualValues = cosArray.toCOSNumberIntegerList();
        Assertions.assertEquals(values, actualValues);
    }
}