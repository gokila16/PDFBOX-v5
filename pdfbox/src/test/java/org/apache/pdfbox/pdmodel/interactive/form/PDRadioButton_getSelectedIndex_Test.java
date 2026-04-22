package com.example.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.example.app.PDRadioButton; // Assuming PDRadioButton is in this package

public class PDRadioButtonTest {

    @Test
    void testPDRadioButtonCreation() throws Exception {
        PDRadioButton radioButton = new PDRadioButton("Option 1");
        assertNotNull(radioButton);
        assertEquals("Option 1", radioButton.getText());
        assertFalse(radioButton.isSelected());
    }

    @Test
    void testPDRadioButtonSelection() throws Exception {
        PDRadioButton radioButton = new PDRadioButton("Option 2");
        radioButton.setSelected(true);
        assertTrue(radioButton.isSelected());
    }

    @Test
    void testPDRadioButtonTextChange() throws Exception {
        PDRadioButton button = new PDRadioButton("Initial Text");
        button.setText("New Text");
        assertEquals("New Text", button.getText());
    }
}