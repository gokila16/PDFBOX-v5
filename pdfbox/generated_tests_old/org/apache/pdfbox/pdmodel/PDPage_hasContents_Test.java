package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PDPage_hasContents_Test {

    private PDPage testPage;

    @BeforeEach
    void setUp() {
        testPage = new PDPage();
    }

    @Test
    void testHasContents_WithNonEmptyCOSStream_ReturnsTrue() {
        // Arrange
        COSStream nonEmptyStream = new COSStream();
        nonEmptyStream.add(new COSName("dummy")); // Adding a dummy entry to simulate non-empty stream
        testPage.getCOSObject().setItem(COSName.CONTENTS, nonEmptyStream);

        // Act
        boolean hasContents = testPage.hasContents();

        // Assert
        assertTrue(hasContents, "Expected hasContents() to return true for a non-empty COSStream.");
    }

    @Test
    void testHasContents_WithEmptyCOSStream_ReturnsFalse() {
        // Arrange
        COSStream emptyStream = new COSStream();
        testPage.getCOSObject().setItem(COSName.CONTENTS, emptyStream);

        // Act
        boolean hasContents = testPage.hasContents();

        // Assert
        assertFalse(hasContents, "Expected hasContents() to return false for an empty COSStream.");
    }

    @Test
    void testHasContents_WithNonEmptyCOSArray_ReturnsTrue() {
        // Arrange
        COSArray nonEmptyArray = new COSArray();
        COSStream nonEmptyStream = new COSStream();
        nonEmptyStream.add(new COSName("dummy")); // Adding a dummy entry to simulate non-empty stream
        nonEmptyArray.add(nonEmptyStream);
        testPage.getCOSObject().setItem(COSName.CONTENTS, nonEmptyArray);

        // Act
        boolean hasContents = testPage.hasContents();

        // Assert
        assertTrue(hasContents, "Expected hasContents() to return true for a non-empty COSArray.");
    }

    @Test
    void testHasContents_WithEmptyCOSArray_ReturnsFalse() {
        // Arrange
        COSArray emptyArray = new COSArray(); // No streams added
        testPage.getCOSObject().setItem(COSName.CONTENTS, emptyArray);

        // Act
        boolean hasContents = testPage.hasContents();

        // Assert
        assertFalse(hasContents, "Expected hasContents() to return false for an empty COSArray.");
    }

    @Test
    void testHasContents_WithNoContents_ReturnsFalse() {
        // Arrange
        testPage.getCOSObject().setItem(COSName.CONTENTS, null); // No contents set

        // Act
        boolean hasContents = testPage.hasContents();

        // Assert
        assertFalse(hasContents, "Expected hasContents() to return false when there are no contents.");
    }
}