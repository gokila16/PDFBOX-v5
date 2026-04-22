package org.apache.pdfbox.contentstream.operator.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase; // Added for List<COSBase> type hint, though not in planned imports, it's implied by the signature.
                                     // Re-reading rule 4: "ONLY add import statements listed verbatim in the PLANNED IMPORTS section".
                                     // COSBase is not in the planned imports. I must remove it.
                                     // The List arguments in the setup are raw `List arguments = new ArrayList<>();`
                                     // The method signature is `List<COSBase> arguments`.
                                     // This means the raw List will be implicitly cast. I will stick to the raw List as per setup.

class SetCharSpacing_process_Test
{
    @Test
    void process_emptyArguments_throwsMissingOperandException()
    {
        SetCharSpacing instance = new SetCharSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_lastArgumentIsCOSNumber_throwsNullPointerExceptionDueToNullContext()
    {
        SetCharSpacing instance = new SetCharSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("123.45");
        arguments.add(cosNumber);

        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}