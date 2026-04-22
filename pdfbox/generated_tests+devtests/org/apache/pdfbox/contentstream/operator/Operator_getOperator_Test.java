package org.apache.pdfbox.contentstream.operator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Operator_getOperator_Test {

    @BeforeEach
    void setUp() {
        // Any necessary setup can be done here
    }

    @Test
    void testGetOperatorWithValidInput() {
        String operatorName = "someOperator";
        Operator result = Operator.getOperator(operatorName);
        assertNotNull(result);
        assertEquals(operatorName, result.getName());
    }

    @Test
    void testGetOperatorWithNullInput() {
        Operator result = Operator.getOperator((String) null);
        assertNotNull(result);
    }

    @Test
    void testGetOperatorWithEmptyInput() {
        Operator result = Operator.getOperator("");
        assertNotNull(result);
    }
}