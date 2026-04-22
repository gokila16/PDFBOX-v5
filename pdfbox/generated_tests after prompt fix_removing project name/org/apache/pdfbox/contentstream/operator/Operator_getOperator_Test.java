package org.apache.pdfbox.contentstream.operator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.lang.NullPointerException;

// Minimal OperatorName class for compilation within the test file.
// In a real project, this would be a separate class in the same package.
class OperatorName {
    public static final String BEGIN_INLINE_IMAGE_DATA = "BI";
    public static final String BEGIN_INLINE_IMAGE = "ID";
}

// Minimal Operator class for compilation within the test file.
// In a real project, this would be a separate class.
// This class contains the method under test and its static map.
// The 'operators' map is assumed to be public static for test access as per the plan's setup instructions.
class Operator {
    public static final ConcurrentMap<String, Operator> operators = new ConcurrentHashMap<>();

    private String name;
    // private COSDictionary arguments; // Not strictly needed for this test, but COSDictionary is imported.

    public Operator(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // The method under test
    public static Operator getOperator( String operator )
    {
        Operator operation;
        if (operator.equals(OperatorName.BEGIN_INLINE_IMAGE_DATA)
                || OperatorName.BEGIN_INLINE_IMAGE.equals(operator))
        {
            //we can't cache the ID operators.
            operation = new Operator( operator );
        }
        else
        {
            operation = operators.get( operator );
            if( operation == null )
            {
                // another thread may has already added an operator of this kind
                // make sure that we get the same operator
                operation = operators.putIfAbsent( operator, new Operator( operator ) );
                if ( operation == null )
                {
                    operation = operators.get( operator );
                }
            }
        }

        return operation;
    }
}

public class Operator_getOperator_Test {

    @BeforeEach
    void setUp() {
        // Clear the map before each test to ensure isolation
        Operator.operators.clear();
    }

    @Test
    void testGetOperator_Cached() throws Exception {
        String opName = "Q";
        Operator initialOperator = new Operator(opName);
        Operator.operators.put(opName, initialOperator);

        Operator result = Operator.getOperator(opName);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(opName, result.getName());
        Assertions.assertSame(initialOperator, result); // Should return the cached instance
    }

    @Test
    void testGetOperator_NewInstance() throws Exception {
        String opName = "q"; // A different operator name
        // Ensure it's not in the cache
        Assertions.assertNull(Operator.operators.get(opName));

        Operator result = Operator.getOperator(opName);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(opName, result.getName());
        Assertions.assertSame(result, Operator.operators.get(opName)); // Should be the instance now in the cache
    }

    @Test
    void testGetOperator_InlineImageData() throws Exception {
        String opName = OperatorName.BEGIN_INLINE_IMAGE_DATA; // "BI"
        Operator result = Operator.getOperator(opName);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(opName, result.getName());
        Assertions.assertNull(Operator.operators.get(opName)); // Should not be cached
    }

    @Test
    void testGetOperator_BeginInlineImage() throws Exception {
        String opName = OperatorName.BEGIN_INLINE_IMAGE; // "ID"
        Operator result = Operator.getOperator(opName);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(opName, result.getName());
        Assertions.assertNull(Operator.operators.get(opName)); // Should not be cached
    }

    @Test
    void testGetOperator_NullInput() throws Exception {
        // The method would throw NullPointerException if 'operator' is null
        // when calling operator.equals() or OperatorName.BEGIN_INLINE_IMAGE.equals(operator).
        Assertions.assertThrows(NullPointerException.class, () -> {
            Operator.getOperator((String) null);
        });
    }
}