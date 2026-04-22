package org.apache.pdfbox.contentstream.operator.text;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber; // Added import for COSNumber
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MoveText_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenArgumentsAreLessThanTwo() throws Exception {
        // Setup:
        MoveText instance = new MoveText(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNullAndArgumentsAreSufficient() throws Exception {
        // Setup:
        MoveText instance = new MoveText(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(COSNumber.get("0")); // Corrected: Use a concrete COSNumber instance
        arguments.add(COSNumber.get("0")); // Corrected: Use a concrete COSNumber instance

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}