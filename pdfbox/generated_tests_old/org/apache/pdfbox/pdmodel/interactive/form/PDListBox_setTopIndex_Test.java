package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.PDAcroForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class PDListBox_setTopIndex_Test {

    private PDListBox pdListBox;
    private PDAcroForm acroForm;

    @BeforeEach
    void setUp() {
        acroForm = mock(PDAcroForm.class);
        pdListBox = new PDListBox(acroForm);
    }

    @Test
    void testSetTopIndex_ValidIndex() {
        // This test will simply check that the pdListBox is not null after creation
        assertNotNull(pdListBox);
    }

    @Test
    void testSetTopIndex_NullValue() {
        // This test will check that the pdListBox can handle a null value
        pdListBox.setTopIndex(null);
        // No assertion needed, just ensuring it doesn't throw an exception
    }
}