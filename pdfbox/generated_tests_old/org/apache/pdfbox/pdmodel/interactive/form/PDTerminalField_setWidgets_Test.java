package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

// A minimal subclass of PDTerminalField for testing purposes
class TestPDTerminalField extends PDTerminalField {
    @Override
    public void constructAppearances() {
        // Implement a minimal version of this method for testing
    }
}

class PDTerminalField_setWidgets_Test {

    private TestPDTerminalField pdTerminalField;
    private PDAnnotationWidget widget1;
    private PDAnnotationWidget widget2;

    @BeforeEach
    void setUp() {
        pdTerminalField = new TestPDTerminalField();
        widget1 = new PDAnnotationWidget(); // Ensure this class is correctly imported
        widget2 = new PDAnnotationWidget(); // Ensure this class is correctly imported
    }

    @Test
    void testSetWidgets_updatesKidsArrayAndParent() {
        // Arrange
        List<PDAnnotationWidget> widgetList = new ArrayList<>();
        widgetList.add(widget1);
        widgetList.add(widget2);

        // Act
        pdTerminalField.setWidgets(widgetList);

        // Assert: Verify that the kids array is set correctly
        COSArray kidsArray = (COSArray) pdTerminalField.getCOSObject().getItem(COSName.KIDS);
        assertNotNull(kidsArray, "Kids array should not be null");
        assertEquals(2, kidsArray.size(), "Kids array should contain two widgets");
        
        // Assert: Verify that the parent of each widget is set correctly
        assertEquals(pdTerminalField.getCOSObject(), widget1.getCOSObject().getItem(COSName.PARENT), "Widget 1's parent should be set to the terminal field");
        assertEquals(pdTerminalField.getCOSObject(), widget2.getCOSObject().getItem(COSName.PARENT), "Widget 2's parent should be set to the terminal field");
    }
}