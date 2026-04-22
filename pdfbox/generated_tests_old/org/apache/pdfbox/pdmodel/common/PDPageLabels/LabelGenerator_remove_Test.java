package org.apache.pdfbox.pdmodel.common.PDPageLabels;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LabelGenerator_remove_Test {

    @Test
    public void testRemoveThrowsUnsupportedOperationException() {
        // Arrange
        LabelGenerator labelGenerator = new LabelGenerator(); // Ensure LabelGenerator is accessible

        // Act & Assert
        UnsupportedOperationException exception = assertThrows(
            UnsupportedOperationException.class,
            () -> labelGenerator.remove(), // Use a lambda expression to call remove
            "Expected remove() to throw an UnsupportedOperationException"
        );

        // Additional assertion to verify the exception message (if needed)
        String expectedMessage = "This is a generator, no removing allowed.";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage, "Exception message should match expected message");
    }
}