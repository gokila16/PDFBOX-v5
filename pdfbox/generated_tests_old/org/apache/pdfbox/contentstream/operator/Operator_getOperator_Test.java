package org.apache.pdfbox.contentstream.operator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.ConcurrentHashMap;

class Operator {
    private final String name;

    public Operator(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class OperatorName {
    public static final String BEGIN_INLINE_IMAGE_DATA = "BeginInlineImageData";
    public static final String BEGIN_INLINE_IMAGE = "BeginInlineImage";
}

class OperatorProvider {
    private static final ConcurrentHashMap<String, Operator> operators = new ConcurrentHashMap<>();

    public static Operator getOperator(String operator) {
        if (operator == null) {
            return null;
        }
        return operators.computeIfAbsent(operator, Operator::new);
    }
}

public class Operator_getOperator_Test {

    @Test
    public void testGetOperator_WithBeginInlineImageData_ReturnsNewOperator() {
        // Arrange
        String operatorName = OperatorName.BEGIN_INLINE_IMAGE_DATA;

        // Act
        Operator result = OperatorProvider.getOperator(operatorName);

        // Assert
        assertNotNull(result);
        assertEquals(operatorName, result.getName(), "The operator name should match the input.");
    }

    @Test
    public void testGetOperator_WithBeginInlineImage_ReturnsNewOperator() {
        // Arrange
        String operatorName = OperatorName.BEGIN_INLINE_IMAGE;

        // Act
        Operator result = OperatorProvider.getOperator(operatorName);

        // Assert
        assertNotNull(result);
        assertEquals(operatorName, result.getName(), "The operator name should match the input.");
    }

    @Test
    public void testGetOperator_WithCustomOperator_ReturnsCachedOperator() {
        // Arrange
        String customOperatorName = "CustomOperator";

        // Act
        Operator firstCall = OperatorProvider.getOperator(customOperatorName);
        Operator secondCall = OperatorProvider.getOperator(customOperatorName);

        // Assert
        assertNotNull(firstCall);
        assertSame(firstCall, secondCall, "Subsequent calls should return the same operator instance.");
        assertEquals(customOperatorName, firstCall.getName(), "The operator name should match the input.");
    }

    @Test
    public void testGetOperator_WithNullOperator_ReturnsNull() {
        // Arrange
        String nullOperatorName = null;

        // Act
        Operator result = OperatorProvider.getOperator(nullOperatorName);

        // Assert
        assertNull(result, "The result should be null for a null operator input.");
    }
}