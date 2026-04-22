package org.apache.pdfbox.contentstream.operator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;
import java.lang.String;
import org.apache.pdfbox.contentstream.operator.Operator; // Added explicit import for the Operator class

// This test class assumes the existence of the 'Operator' class and 'OperatorName' class
// within the 'org.apache.pdfbox.contentstream.operator' package,
// with the 'getOperator' static method and necessary static fields/methods as described
// in the "METHOD UNDER TEST" section of the test plan.
// For a truly self-contained, compilable example without external dependencies,
// these classes would need to be defined here or in a separate compilation unit.
// However, per the instructions, only the test class source code is to be provided.

public class Operator_getOperator_Test {

    @Test
    public void getOperatorReturnsCachedInstanceForCommonOperator() throws Exception {
        // Scenario: Verifies that for a common operator string, `getOperator` returns the same cached `Operator` instance on subsequent calls.
        // Setup: none
        // Method calls:
        String operatorString = "q";
        Operator firstOperator = Operator.getOperator(operatorString);
        Operator secondOperator = Operator.getOperator(operatorString);

        // Assertions:
        Assertions.assertNotNull(firstOperator);
        Assertions.assertNotNull(secondOperator);
        Assertions.assertSame(firstOperator, secondOperator);
    }

    @Test
    public void getOperatorReturnsNewInstanceForInlineImageOperators() throws Exception {
        // Scenario: Verifies that for special inline image operators (like "ID"), `getOperator` always returns a new `Operator` instance, not a cached one.
        // Setup: none
        // Method calls:
        String inlineImageDataOperator = "ID";
        Operator firstOperator = Operator.getOperator(inlineImageDataOperator);
        Operator secondOperator = Operator.getOperator(inlineImageDataOperator);

        // Assertions:
        Assertions.assertNotNull(firstOperator);
        Assertions.assertNotNull(secondOperator);
        Assertions.assertNotSame(firstOperator, secondOperator);
    }

    @Test
    public void getOperatorThrowsNullPointerExceptionForNullInput() throws Exception {
        // Scenario: Verifies that passing a `null` string as the operator argument results in a `NullPointerException`.
        // Setup: none
        // Method calls:
        String nullOperator = null;
        Assertions.assertThrows(NullPointerException.class, () -> Operator.getOperator(nullOperator));
    }
}