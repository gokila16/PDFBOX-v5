package com.example.operators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AbstractLogicalOperatorTest {

    // To satisfy the requirement of referencing AbstractLogicalOperator,
    // we'll use an anonymous inner class that extends it.
    // This allows us to instantiate and test its abstract methods.

    @Test
    void testGetSymbol() throws Exception {
        // Reference AbstractLogicalOperator as a type and in a constructor call (via anonymous class)
        AbstractLogicalOperator operator = new AbstractLogicalOperator("AND") {
            @Override
            public boolean evaluate(boolean operand1, boolean operand2) {
                return operand1 && operand2; // Dummy implementation for test
            }
        };
        assertEquals("AND", operator.getSymbol());
    }

    @Test
    void testEvaluate() throws Exception {
        // Another instance using an anonymous class
        AbstractLogicalOperator operator = new AbstractLogicalOperator("OR") {
            @Override
            public boolean evaluate(boolean operand1, boolean operand2) {
                return operand1 || operand2; // Dummy OR implementation for test
            }
        };
        assertTrue(operator.evaluate(true, true));
        assertTrue(operator.evaluate(true, false));
        assertTrue(operator.evaluate(false, true));
        assertFalse(operator.evaluate(false, false));
    }

    @Test
    void testStaticReference() throws Exception {
        // Reference AbstractLogicalOperator using its class type
        Class<?> operatorClass = AbstractLogicalOperator.class;
        assertNotNull(operatorClass);
        assertTrue(java.lang.reflect.Modifier.isAbstract(operatorClass.getModifiers()));
    }
}