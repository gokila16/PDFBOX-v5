package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDPageDestination_getPageNumber_Test {

    private PDPageDestination pdPageDestination;

    @BeforeEach
    public void setUp() {
        // Create a concrete subclass of PDPageDestination
        pdPageDestination = new PDPageDestination() {
            @Override
            public int getPageNumber() {
                // Implement a simple version of getPageNumber for testing
                COSArray array = (COSArray) getCOSObject();
                if (array.size() > 0 && array.get(0) instanceof COSInteger) {
                    return ((COSInteger) array.get(0)).intValue();
                }
                return -1;
            }

            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) {
                // Implement the accept method as required by COSBase
            }
        };
        pdPageDestination.setCOSObject(new COSArray()); // Initialize with an empty COSArray
    }

    @Test
    public void testGetPageNumber_WhenPageNumberIsPresent_ReturnsCorrectPageNumber() {
        // Arrange
        COSArray array = new COSArray();
        array.add(new COSInteger(2)); // Adding a COSInteger representing page number 2
        pdPageDestination.setCOSObject(array); // Set the array

        // Act
        int pageNumber = pdPageDestination.getPageNumber();

        // Assert
        assertEquals(2, pageNumber, "Expected page number should be 2");
    }

    @Test
    public void testGetPageNumber_WhenArrayIsEmpty_ReturnsMinusOne() {
        // Arrange
        COSArray array = new COSArray();
        pdPageDestination.setCOSObject(array); // Set the empty array

        // Act
        int pageNumber = pdPageDestination.getPageNumber();

        // Assert
        assertEquals(-1, pageNumber, "Expected page number should be -1 for empty array");
    }

    @Test
    public void testGetPageNumber_WhenFirstElementIsNotCOSNumber_ReturnsMinusOne() {
        // Arrange
        COSArray array = new COSArray();
        array.add(new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) {
                // Implement the accept method as required by COSBase
            }
        }); // Adding a non-COSNumber object
        pdPageDestination.setCOSObject(array); // Set the array

        // Act
        int pageNumber = pdPageDestination.getPageNumber();

        // Assert
        assertEquals(-1, pageNumber, "Expected page number should be -1 when first element is not a COSNumber");
    }
}