package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetTextRenderingMode_process_Test {

    @Test
    public void testMissingOperandExceptionThrown() throws Exception {
        SetTextRenderingMode instance = new SetTextRenderingMode((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void testReturnWhenBaseNotCOSNumber() throws IOException {
        SetTextRenderingMode instance = new SetTextRenderingMode((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSBase() {});
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void testReturnWhenValOutOfRange() throws IOException {
        SetTextRenderingMode instance = new SetTextRenderingMode((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber mode = COSNumber.get("-1");
        arguments.add(mode);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void testSetRenderingMode() throws IOException {
        SetTextRenderingMode instance = new SetTextRenderingMode((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber mode = COSNumber.get("0");
        arguments.add(mode);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
        // TODO: Verify that the rendering mode is set correctly (requires access to internal state)
    }
}