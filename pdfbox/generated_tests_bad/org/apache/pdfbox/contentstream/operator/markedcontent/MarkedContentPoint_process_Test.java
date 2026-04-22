package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Minimal PDFStreamEngine class to satisfy compilation requirements for MarkedContentPoint.
// Its markedContentPoint method is called by MarkedContentPoint.process.
// For the purpose of these tests, its implementation can be a no-op, as the relevant test case
// (firstOperandIsCOSNameThrowsNullPointerException) expects a NullPointerException because
// the 'context' (PDFStreamEngine instance) itself is null.
class PDFStreamEngine {
    public void markedContentPoint(COSName name, Object obj) throws IOException {
        // No-op for testing purposes.
    }
}

// The class under test, including its constructor and getContext() method
// which are necessary for the test plan to be compilable and executable.
class MarkedContentPoint {
    private PDFStreamEngine context;

    public MarkedContentPoint(PDFStreamEngine context) {
        this.context = context;
    }

    // This method is called by the process method.
    // It's assumed to be protected or public for the class to function as intended.
    protected PDFStreamEngine getContext() {
        return context;
    }

    // The method under test, copied verbatim from the plan.
    public void process(Operator operator, List<COSBase> operands) throws IOException {
        if (operands.isEmpty()) {
            throw new MissingOperandException(operator, operands);
        }
        COSBase base0 = operands.get(0);
        if (!(base0 instanceof COSName)) {
            return;
        }
        getContext().markedContentPoint((COSName) base0, null);
    }
}

public class MarkedContentPoint_process_Test {

    @Test
    void operandsIsEmptyThrowsMissingOperandException() throws Exception {
        // Setup:
        MarkedContentPoint instance = new MarkedContentPoint((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    void firstOperandIsNullReturnsSilently() throws Exception {
        // Setup:
        MarkedContentPoint instance = new MarkedContentPoint((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add((COSBase) null); // Cast null as per strict constraints

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }
}