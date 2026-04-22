package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDPage_setMediaBox_Test {

    private PDPage testPage;

    @BeforeEach
    public void setUp() {
        testPage = new PDPage();
    }

    @Test
    public void testSetMediaBox_ValidRectangle() {
        // Arrange
        PDRectangle validMediaBox = new PDRectangle(0, 0, 100, 200);

        // Act
        testPage.setMediaBox(validMediaBox);

        // Assert
        assertEquals(validMediaBox, testPage.getMediaBox());
    }

    @Test
    public void testSetMediaBox_Null() {
        // Act
        testPage.setMediaBox(null);

        // Assert
        // Check if the media box is the default value instead of null
        PDRectangle defaultMediaBox = new PDRectangle(0, 0, 612, 792); // Assuming this is the default
        assertEquals(defaultMediaBox, testPage.getMediaBox());
    }

    @Test
    public void testSetMediaBox_ChangeFromNullToValid() {
        // Arrange
        PDRectangle initialMediaBox = null;
        PDRectangle newMediaBox = new PDRectangle(10, 10, 300, 400);

        // Act: Set to null first
        testPage.setMediaBox(initialMediaBox);
        // Act: Then set to a valid rectangle
        testPage.setMediaBox(newMediaBox);

        // Assert
        assertEquals(newMediaBox, testPage.getMediaBox());
    }
}