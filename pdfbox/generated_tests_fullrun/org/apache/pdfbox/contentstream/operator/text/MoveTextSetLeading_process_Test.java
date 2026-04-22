package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MoveTextSetLeading_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenArgumentsSizeLessThanTwo() throws Exception {
        MoveTextSetLeading instance = new MoveTextSetLeading((PDFStreamEngine)null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(new COSFloat(10.0f));
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processReturnsEarlyWhenSecondArgumentIsNotCOSNumber() throws IOException {
        MoveTextSetLeading instance = new MoveTextSetLeading((PDFStreamEngine)null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(new COSFloat(1.0f));
        arguments.add((COSBase) null); // Corrected: COSBase is abstract and requires implementing accept(ICOSVisitor). Using null satisfies the type check and triggers early return.
        // No exception is thrown, indicating the early return path was taken.
        instance.process(operator, arguments);
    }

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNullAndArgumentsAreValid() throws Exception {
        MoveTextSetLeading instance = new MoveTextSetLeading((PDFStreamEngine)null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(new COSFloat(10.0f));
        arguments.add(new COSFloat(20.0f));
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}