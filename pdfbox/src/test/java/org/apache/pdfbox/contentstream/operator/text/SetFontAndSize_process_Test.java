package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SetFontAndSize_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenArgumentsAreEmpty() throws Exception {
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        SetFontAndSize instance = new SetFontAndSize(pdfStreamEngine);
        assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processThrowsMissingOperandExceptionWhenArgumentsHaveOneElement() throws Exception {
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(new COSName("Font"));
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        SetFontAndSize instance = new SetFontAndSize(pdfStreamEngine);
        assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processReturnsWhenFirstArgumentIsNotCOSName() throws Exception {
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(COSNumber.get("10"));
        arguments.add(COSNumber.get("12"));
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        SetFontAndSize instance = new SetFontAndSize(pdfStreamEngine);
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processReturnsWhenSecondArgumentIsNotCOSNumber() throws Exception {
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(new COSName("Font"));
        arguments.add(new COSName("Size"));
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        SetFontAndSize instance = new SetFontAndSize(pdfStreamEngine);
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}