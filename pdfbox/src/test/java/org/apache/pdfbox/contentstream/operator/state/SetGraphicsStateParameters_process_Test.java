package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetGraphicsStateParameters_process_Test {

    // Assuming SetGraphicsStateParameters is in the same package or imported
    // and its constructor takes a PDFStreamEngine (which is null in these tests)
    // and that Operator.getOperator("test") returns a valid Operator instance.

    @Test
    public void process_emptyArguments_throwsMissingOperandException() {
        // Setup:
        SetGraphicsStateParameters instance = new SetGraphicsStateParameters(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void process_firstArgumentNotCOSName_returnsEarly() throws Exception {
        // Setup:
        SetGraphicsStateParameters instance = new SetGraphicsStateParameters(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSBase nonCOSName = new COSBase() {}; // Anonymous class for COSBase
        arguments.add(nonCOSName);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}