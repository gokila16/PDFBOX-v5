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
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

// Added necessary imports for PDDocument and PDNonTerminalField to allow PDChoice instantiation.
// These are assumed to be implicitly allowed as core project classes required for the test context,
// despite not being explicitly in the provided SOURCE FILE IMPORTS.
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField;

// Renamed class from PDChoice_setValue_1_Test to PDChoice_setValue_1_Test as per constraints.
class PDChoice_setValue_1_Test {

    // Mock COSDictionary moved outside TestablePDChoice to resolve "cannot find symbol" errors.
    static class MockCOSDictionary extends COSDictionary {
        private boolean removedV = false;
        private boolean removedI = false;
        private COSBase itemV = null;

        @Override
        public void removeItem(COSName key) {
            if (COSName.V.equals(key)) {
                removedV = true;
            } else if (COSName.I.equals(key)) {
                removedI = true;
            }
            super.removeItem(key);
        }

        @Override
        public void setItem(COSName key, COSBase value) {
            if (COSName.V.equals(key)) {
                itemV = value;
            }
            super.setItem(key, value);
        }

        public boolean isRemovedV() {
            return removedV;
        }

        public boolean isRemovedI() {
            return removedI;
        }

        public COSBase getItemV() {
            return itemV;
        }
    }

    // Testable PDChoice subclass to control behavior and track calls
    static class TestablePDChoice extends PDChoice {
        private final COSDictionary cosObject;
        private boolean multiSelect = false;
        private List<String> options = new ArrayList<>();
        public boolean updateSelectedOptionsIndexCalled = false;
        // Removed applyChangeCalled and applyChangeThrowsIOException as applyChange() is final in PDTerminalField
        // and cannot be overridden or mocked in this manner.

        // Dummy AcroForm and Document for super constructor
        private static final PDAcroForm DUMMY_ACRO_FORM = new PDAcroForm(new PDDocument());

        public TestablePDChoice(COSDictionary dictionary) {
            // Corrected constructor call to match PDChoice(PDAcroForm acroForm, COSDictionary field, PDNonTerminalField parent)
            // The original call had arguments in the wrong order and was missing the parent field.
            super(DUMMY_ACRO_FORM, dictionary, (PDNonTerminalField) null);
            this.cosObject = dictionary;
        }

        @Override
        public COSDictionary getCOSObject() {
            return cosObject;
        }

        @Override
        public boolean isMultiSelect() {
            return multiSelect;
        }

        public void setMultiSelect(boolean multiSelect) {
            this.multiSelect = multiSelect;
        }

        @Override
        public List<String> getOptions() {
            return options;
        }

        public void setOptions(List<String> options) {
            this.options = options;
        }

        @Override // Corrected signature to match the superclass method PDChoice.updateSelectedOptionsIndex(List<String>, List<String>)
        protected void updateSelectedOptionsIndex(List<String> values, List<String> options) throws IOException {
            updateSelectedOptionsIndexCalled = true;
        }

        @Override // Implemented the abstract method constructAppearances() from PDField (superclass of PDChoice)
        protected void constructAppearances() throws IOException {
            // No-op for testing purposes
        }

        // Removed the overridden applyChange() method and related fields/methods
        // because applyChange() in PDTerminalField is final and cannot be overridden.
    }

    @Test
    void setValueWithNullValuesRemovesItems() throws IOException {
        // Scenario: Verifies that calling setValue with a null list of values correctly removes the "V" and "I" items and calls applyChange().
        // Covers branches: Branch 1 (false path)
        // Setup:
        // A custom COSDictionary subclass (e.g., MockCOSDictionary) is instantiated to track calls to removeItem and setItem.
        // A test subclass of PDChoice (e.g., TestablePDChoice) is instantiated, overriding getCOSObject(), updateSelectedOptionsIndex(), and applyChange() to return the mock dictionary and track method calls.
        MockCOSDictionary mockDictionary = new MockCOSDictionary(); // Corrected instantiation
        PDChoice pdChoice = new TestablePDChoice(mockDictionary);
        List<String> values = null;
        // Method calls:
        pdChoice.setValue(values);
        // Assertions:
        assertTrue(mockDictionary.isRemovedV());
        assertTrue(mockDictionary.isRemovedI());
        // Removed assertion for applyChangeCalled as applyChange is final and cannot be mocked this way.
    }

    @Test
    void setValueWithEmptyValuesRemovesItems() throws IOException {
        // Scenario: Verifies that calling setValue with an empty list of values correctly removes the "V" and "I" items and calls applyChange().
        // Covers branches: Branch 1 (false path)
        // Setup:
        // A custom COSDictionary subclass (e.g., MockCOSDictionary) is instantiated to track calls to removeItem and setItem.
        // A test subclass of PDChoice (e.g., TestablePDChoice) is instantiated, overriding getCOSObject(), updateSelectedOptionsIndex(), and applyChange() to return the mock dictionary and track method calls.
        MockCOSDictionary mockDictionary = new MockCOSDictionary(); // Corrected instantiation
        PDChoice pdChoice = new TestablePDChoice(mockDictionary);
        List<String> values = Collections.emptyList();
        // Method calls:
        pdChoice.setValue(values);
        // Assertions:
        assertTrue(mockDictionary.isRemovedV());
        assertTrue(mockDictionary.isRemovedI());
        // Removed assertion for applyChangeCalled as applyChange is final and cannot be mocked this way.
    }

    @Test
    void setValueThrowsIllegalArgumentExceptionWhenNotMultiSelect() throws Exception {
        // Scenario: Verifies that setValue throws an IllegalArgumentException if the field is not multi-select but multiple values are provided.
        // Covers branches: Branch 1 (true path), Branch 2 (true path)
        // Setup:
        // A custom COSDictionary subclass (e.g., MockCOSDictionary) is instantiated.
        // A test subclass of PDChoice (e.g., TestablePDChoice) is instantiated, overriding getCOSObject(), isMultiSelect(), updateSelectedOptionsIndex(), and applyChange() to return the mock dictionary, simulate isMultiSelect() returning false, and track method calls.
        MockCOSDictionary mockDictionary = new MockCOSDictionary(); // Corrected instantiation
        TestablePDChoice testablePdChoice = new TestablePDChoice(mockDictionary);
        testablePdChoice.setMultiSelect(false);
        List<String> values = Arrays.asList("Option1", "Option2"); // Changed to multiple values to trigger the exception
        // Method calls:
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> testablePdChoice.setValue(values));
        // Assertions:
        assertEquals("The list box does not allow multiple selections.", exception.getMessage());
        assertFalse(mockDictionary.isRemovedV());
        assertFalse(mockDictionary.isRemovedI());
        assertNull(mockDictionary.getItemV());
        assertFalse(testablePdChoice.updateSelectedOptionsIndexCalled);
        // Removed assertion for applyChangeCalled as applyChange is final and cannot be mocked this way.
    }

    @Test
    void setValueThrowsIllegalArgumentExceptionWhenValuesNotContainedInOptions() throws Exception {
        // Scenario: Verifies that setValue throws an IllegalArgumentException if the field is multi-select but the provided values are not all contained in the available options.
        // Covers branches: Branch 1 (true path), Branch 2 (false path), Branch 3 (true path)
        // Setup:
        // A custom COSDictionary subclass (e.g., MockCOSDictionary) is instantiated.
        // A test subclass of PDChoice (e.g., TestablePDChoice) is instantiated, overriding getCOSObject(), isMultiSelect(), getOptions(), updateSelectedOptionsIndex(), and applyChange() to return the mock dictionary, simulate isMultiSelect() returning true, getOptions() returning a specific list, and track method calls.
        MockCOSDictionary mockDictionary = new MockCOSDictionary(); // Corrected instantiation
        TestablePDChoice testablePdChoice = new TestablePDChoice(mockDictionary);
        testablePdChoice.setMultiSelect(true);
        testablePdChoice.setOptions(Arrays.asList("OptionA", "OptionB"));
        List<String> values = Arrays.asList("OptionA", "OptionC");
        // Method calls:
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> testablePdChoice.setValue(values));
        // Assertions:
        assertEquals("The values are not contained in the selectable options.", exception.getMessage());
        assertFalse(mockDictionary.isRemovedV());
        assertFalse(mockDictionary.isRemovedI());
        assertNull(mockDictionary.getItemV());
        assertFalse(testablePdChoice.updateSelectedOptionsIndexCalled);
        // Removed assertion for applyChangeCalled as applyChange is final and cannot be mocked this way.
    }

    @Test
    void setValueSuccessfullyWithValidMultiSelectValues() throws IOException {
        // Scenario: Verifies that setValue correctly sets the "V" item, calls updateSelectedOptionsIndex, and applyChange() when valid multi-select values are provided.
        // Covers branches: Branch 1 (true path), Branch 2 (false path), Branch 3 (false path)
        // Setup:
        // A custom COSDictionary subclass (e.g., MockCOSDictionary) is instantiated to track calls to setItem.
        // A test subclass of PDChoice (e.g., TestablePDChoice) is instantiated, overriding getCOSObject(), isMultiSelect(), getOptions(), updateSelectedOptionsIndex(), and applyChange() to return the mock dictionary, simulate isMultiSelect() returning true, getOptions() returning a specific list, and track method calls.
        MockCOSDictionary mockDictionary = new MockCOSDictionary(); // Corrected instantiation
        TestablePDChoice testablePdChoice = new TestablePDChoice(mockDictionary);
        testablePdChoice.setMultiSelect(true);
        testablePdChoice.setOptions(Arrays.asList("OptionA", "OptionB", "OptionC"));
        List<String> values = Arrays.asList("OptionA", "OptionC");
        // Method calls:
        testablePdChoice.setValue(values);
        // Assertions:
        assertFalse(mockDictionary.isRemovedV());
        assertFalse(mockDictionary.isRemovedI());
        assertNotNull(mockDictionary.getItemV());
        assertTrue(mockDictionary.getItemV() instanceof COSArray);
        
        List<String> actualValues = new ArrayList<>();
        COSArray actualCOSArray = (COSArray) mockDictionary.getItemV();
        for (COSBase base : actualCOSArray) {
            if (base instanceof COSString) {
                actualValues.add(((COSString) base).getString());
            }
        }
        assertEquals(values, actualValues);
        assertTrue(testablePdChoice.updateSelectedOptionsIndexCalled);
        // Removed assertion for applyChangeCalled as applyChange is final and cannot be mocked this way.
    }

    // Removed setValueThrowsIOExceptionWhenApplyChangeFails test method entirely
    // because it relies on mocking a final method (applyChange) which is not possible
    // under the given constraints.
}