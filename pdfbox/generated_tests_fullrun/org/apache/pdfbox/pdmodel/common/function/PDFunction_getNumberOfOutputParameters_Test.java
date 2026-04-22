package org.apache.pdfbox.pdmodel.common.function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.IOException;

public class PDFunction_getNumberOfOutputParameters_Test
{
    // A concrete subclass of PDFunction for testing purposes, as PDFunction is abstract.
    // This mock class allows us to control the return value of getRangeValues().
    private static class MockPDFunction extends PDFunction
    {
        private COSArray mockRangeValues;

        public MockPDFunction(COSDictionary functionDictionary, COSArray rangeValues) throws IOException
        {
            super(functionDictionary);
            this.mockRangeValues = rangeValues;
        }

        @Override
        public COSArray getRangeValues()
        {
            return mockRangeValues;
        }

        // Dummy implementations for other abstract methods
        @Override
        public int getFunctionType()
        {
            return 0;
        }

        @Override
        public float[] eval(float[] input) throws IOException
        {
            return new float[0];
        }
    }

    @Test
    void getNumberOfOutputParameters_firstCall_rangeIsNull() throws Exception
    {
        // Setup:
        COSDictionary dummyDictionary = new COSDictionary();
        COSArray nullRange = (COSArray) null;
        PDFunction function = new MockPDFunction(dummyDictionary, nullRange);

        // Method calls:
        // function.getNumberOfOutputParameters() // Implicitly called by assertion

        // Assertions:
        assertEquals(0, function.getNumberOfOutputParameters());
    }

    @Test
    void getNumberOfOutputParameters_firstCall_rangeIsEmptyArray() throws Exception
    {
        // Setup:
        COSArray emptyRange = new COSArray();
        COSDictionary dummyDictionary = new COSDictionary();
        PDFunction function = new MockPDFunction(dummyDictionary, emptyRange);

        // Method calls:
        // function.getNumberOfOutputParameters() // Implicitly called by assertion

        // Assertions:
        assertEquals(0, function.getNumberOfOutputParameters());
    }

    @Test
    void getNumberOfOutputParameters_subsequentCall_cachedValueReturned() throws Exception
    {
        // Setup:
        COSDictionary dummyDictionary = new COSDictionary();
        COSArray nullRange = (COSArray) null;
        PDFunction function = new MockPDFunction(dummyDictionary, nullRange);
        function.getNumberOfOutputParameters(); // First call to populate cache

        // Method calls:
        // function.getNumberOfOutputParameters() // Implicitly called by assertion

        // Assertions:
        assertEquals(0, function.getNumberOfOutputParameters());
    }
}