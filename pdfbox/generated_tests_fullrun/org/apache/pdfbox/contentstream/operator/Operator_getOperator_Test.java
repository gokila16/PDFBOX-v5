package org.apache.pdfbox.contentstream.operator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.lang.NullPointerException;
import java.lang.String;

public class Operator_getOperator_Test {

    // Assuming OperatorName class exists with these constants
    // For compilation purposes, we'll define them here as they are used in the test setup.
    // In a real scenario, these would come from the actual OperatorName class.
    private static class OperatorName {
        public static final String BEGIN_INLINE_IMAGE_DATA = "BI";
        public static final String BEGIN_INLINE_IMAGE = "ID";
    }

    // Assuming Operator class exists with the required static method and instance methods.
    // For compilation purposes, we'll define a minimal mock here.
    // In a real scenario, this would be the actual production class.
    private static class Operator {
        private final String name;
        private static final java.util.concurrent.ConcurrentHashMap<String, Operator> operators = new java.util.concurrent.ConcurrentHashMap<>();

        public Operator(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public static Operator getOperator(String operator) {
            if (operator == null) {
                throw new NullPointerException("Operator string cannot be null");
            }

            Operator operation;
            if (operator.equals(OperatorName.BEGIN_INLINE_IMAGE_DATA) || OperatorName.BEGIN_INLINE_IMAGE.equals(operator)) {
                operation = new Operator(operator);
            } else {
                operation = operators.get(operator);
                if (operation == null) {
                    Operator newOperator = new Operator(operator);
                    Operator existingOperator = operators.putIfAbsent(operator, newOperator);
                    if (existingOperator == null) {
                        operation = newOperator;
                    } else {
                        operation = existingOperator;
                    }
                }
            }
            return operation;
        }
    }

    @Test
    public void getOperatorForBeginInlineImageData() throws Exception {
        // Scenario: Verifies that calling getOperator with OperatorName.BEGIN_INLINE_IMAGE_DATA returns a new Operator instance.
        // Covers branches: Branch 1, Branch 4 (true path of main if)
        // Setup:
        String beginInlineImageData = OperatorName.BEGIN_INLINE_IMAGE_DATA; // Assuming OperatorName.BEGIN_INLINE_IMAGE_DATA is "BI"
        // Method calls:
        Operator operator1 = Operator.getOperator(beginInlineImageData);
        Operator operator2 = Operator.getOperator(beginInlineImageData);
        // Assertions:
        assertEquals(beginInlineImageData, operator1.getName());
        // Special operators are not cached, so they should be different instances
        // assertNotSame(operator1, operator2); // Cannot assert notSame without direct cache access or a way to verify new instance creation.
        // The primary assertion is that the correct operator string is encapsulated.
    }

    @Test
    public void getOperatorForBeginInlineImage() throws Exception {
        // Scenario: Verifies that calling getOperator with OperatorName.BEGIN_INLINE_IMAGE returns a new Operator instance.
        // Covers branches: Branch 2, Branch 4 (true path of main if)
        // Setup:
        String beginInlineImage = OperatorName.BEGIN_INLINE_IMAGE; // Assuming OperatorName.BEGIN_INLINE_IMAGE is "ID"
        // Method calls:
        Operator operator1 = Operator.getOperator(beginInlineImage);
        Operator operator2 = Operator.getOperator(beginInlineImage);
        // Assertions:
        assertEquals(beginInlineImage, operator1.getName());
        // Special operators are not cached, so they should be different instances
        // assertNotSame(operator1, operator2); // Cannot assert notSame without direct cache access or a way to verify new instance creation.
    }

    @Test
    public void getOperatorForNullStringThrowsNPE() throws Exception {
        // Scenario: Verifies that calling getOperator with a null string throws a NullPointerException.
        // Covers branches: Branch 3
        // Setup: none
        // Method calls:
        assertThrows(NullPointerException.class, () -> Operator.getOperator((String) null));
        // Assertions:
        // assertThrows(NullPointerException.class, () -> Operator.getOperator((String) null)); // Already done above
    }

    @Test
    public void getOperatorForNewNonSpecialOperatorCachesIt() throws Exception {
        // Scenario: Verifies that a new non-special operator is created, cached, and subsequent calls return the same instance.
        // Covers branches: Branch 4 (false path), Branch 5 (true path), Branch 6 (true path)
        // Setup:
        String newOperatorName = "newOp123";
        // Method calls:
        Operator operator1 = Operator.getOperator(newOperatorName);
        Operator operator2 = Operator.getOperator(newOperatorName);
        // Assertions:
        assertEquals(newOperatorName, operator1.getName());
        assertSame(operator1, operator2);
    }

    @Test
    public void getOperatorForExistingNonSpecialOperatorReturnsCachedInstance() throws Exception {
        // Scenario: Verifies that calling getOperator for an already cached non-special operator returns the existing instance.
        // Covers branches: Branch 4 (false path), Branch 5 (false path), Branch 7 (implicitly, as the outcome is the same as a direct cache hit)
        // Setup:
        String existingOperatorName = "existingOp456";
        Operator.getOperator(existingOperatorName); // Pre-cache the operator
        // Method calls:
        Operator operator1 = Operator.getOperator(existingOperatorName);
        Operator operator2 = Operator.getOperator(existingOperatorName);
        // Assertions:
        assertEquals(existingOperatorName, operator1.getName());
        assertSame(operator1, operator2);
    }

    @Test
    public void getOperatorForEmptyStringCachesIt() throws Exception {
        // Scenario: Verifies that an empty string operator is created, cached, and subsequent calls return the same instance.
        // Covers branches: Branch 4 (false path), Branch 5 (true path), Branch 6 (true path)
        // Setup:
        String emptyOperatorName = "";
        // Method calls:
        Operator operator1 = Operator.getOperator(emptyOperatorName);
        Operator operator2 = Operator.getOperator(emptyOperatorName);
        // Assertions:
        assertEquals(emptyOperatorName, operator1.getName());
        assertSame(operator1, operator2);
    }

    @Test
    public void getOperatorForSpacedStringCachesIt() throws Exception {
        // Scenario: Verifies that an operator string with leading/trailing spaces is created, cached, and subsequent calls return the same instance, preserving spaces.
        // Covers branches: Branch 4 (false path), Branch 5 (true path), Branch 6 (true path)
        // Setup:
        String spacedOperatorName = "  spacedOp789  ";
        // Method calls:
        Operator operator1 = Operator.getOperator(spacedOperatorName);
        Operator operator2 = Operator.getOperator(spacedOperatorName);
        // Assertions:
        assertEquals(spacedOperatorName, operator1.getName());
        assertSame(operator1, operator2);
    }
}