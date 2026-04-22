package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PDChoice_setOptions_1_Test {

    private PDChoice pdChoice;

    @BeforeEach
    void setUp() {
        // Initialize a PDChoice instance (assuming a constructor is available)
        pdChoice = new PDChoice(); // Replace with a concrete subclass if necessary
    }

    @Test
    void testSetOptions_WithValidInput_ShouldSetOptionsCorrectly() {
        // Arrange
        List<String> exportValues = Arrays.asList("value1", "value2");
        List<String> displayValues = Arrays.asList("Display 1", "Display 2");

        // Act
        pdChoice.setOptions(exportValues, displayValues);

        // Assert
        COSArray options = (COSArray) pdChoice.getCOSObject().getItem(COSName.OPT);
        assertNotNull(options);
        assertEquals(2, options.size());
        assertEquals("value1", ((COSString) options.get(0)).getString());
        assertEquals("Display 1", ((COSString) options.get(1)).getString());
        assertEquals("value2", ((COSString) options.get(2)).getString());
        assertEquals("Display 2", ((COSString) options.get(3)).getString());
    }

    @Test
    void testSetOptions_WithNullValues_ShouldRemoveOptions() {
        // Act
        pdChoice.setOptions(null, null);

        // Assert
        assertNull(pdChoice.getCOSObject().getItem(COSName.OPT));
    }

    @Test
    void testSetOptions_WithEmptyLists_ShouldRemoveOptions() {
        // Act
        pdChoice.setOptions(Collections.emptyList(), Collections.emptyList());

        // Assert
        assertNull(pdChoice.getCOSObject().getItem(COSName.OPT));
    }

    @Test
    void testSetOptions_WithDifferentSizes_ShouldThrowIllegalArgumentException() {
        // Arrange
        List<String> exportValues = Arrays.asList("value1");
        List<String> displayValues = Arrays.asList("Display 1", "Display 2");

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdChoice.setOptions(exportValues, displayValues);
        });
        assertEquals("The number of entries for exportValue and displayValue shall be the same.", exception.getMessage());
    }
}