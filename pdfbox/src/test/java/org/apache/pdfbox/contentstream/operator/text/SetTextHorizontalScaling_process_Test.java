package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetTextHorizontalScaling_process_Test
{
    @Test
    public void testProcessWithEmptyArgumentsThrowsMissingOperandException() throws IOException
    {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void testProcessWithNullCOSBaseArgumentReturnsEarly() throws IOException
    {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(null);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void testProcessWithCOSNumberArgumentThrowsNullPointerException() throws IOException
    {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1.0");
        arguments.add(cosNumber);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}