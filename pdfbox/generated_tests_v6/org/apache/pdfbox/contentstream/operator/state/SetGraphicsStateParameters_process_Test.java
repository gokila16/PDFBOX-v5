package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SetGraphicsStateParameters_process_Test {

    @Test
    void processWithValidCOSName() throws IOException {
        PDFStreamEngine pdfStreamEngine = (PDFStreamEngine) null; // Cast null to avoid compilation error
        SetGraphicsStateParameters instance = new SetGraphicsStateParameters(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSName("ValidCOSName")); // Use the constructor to create COSName
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithEmptyArguments() throws IOException {
        PDFStreamEngine pdfStreamEngine = (PDFStreamEngine) null; // Cast null to avoid compilation error
        SetGraphicsStateParameters instance = new SetGraphicsStateParameters(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processWithNonCOSName() throws IOException {
        PDFStreamEngine pdfStreamEngine = (PDFStreamEngine) null; // Cast null to avoid compilation error
        SetGraphicsStateParameters instance = new SetGraphicsStateParameters(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSBase() {}); // Adding a non-COSName instance
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}