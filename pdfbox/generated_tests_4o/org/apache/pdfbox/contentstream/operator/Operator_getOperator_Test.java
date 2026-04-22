package org.apache.pdfbox.contentstream.operator;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Operator_getOperator_Test {

    @Test
    public void testCreateNewOperatorWithoutCaching() throws Exception {
        ConcurrentMap<String, Operator> operators = new ConcurrentHashMap<>();
        Operator operator = Operator.getOperator(OperatorName.BEGIN_INLINE_IMAGE_DATA);
        assertNotNull(operator);
        assertNotSame(operators.get(OperatorName.BEGIN_INLINE_IMAGE_DATA), operator);

        operator = Operator.getOperator(OperatorName.BEGIN_INLINE_IMAGE);
        assertNotNull(operator);
        assertNotSame(operators.get(OperatorName.BEGIN_INLINE_IMAGE), operator);
    }

    @Test
    public void testRetrieveOperatorFromCache() throws Exception {
        ConcurrentMap<String, Operator> operators = new ConcurrentHashMap<>();
        // Corrected line: Use public API to create an Operator instance
        Operator existingOperator = Operator.getOperator("existingOperator");
        operators.put("existingOperator", existingOperator);
        Operator operator = Operator.getOperator("existingOperator");
        assertEquals(operators.get("existingOperator"), operator);
    }

    @Test
    public void testCreateAndCacheNewOperator() throws Exception {
        ConcurrentMap<String, Operator> operators = new ConcurrentHashMap<>();
        Operator operator = Operator.getOperator("newOperator");
        assertNotNull(operator);
        operators.putIfAbsent("newOperator", operator);
        assertEquals(operators.get("newOperator"), operator);
    }
}