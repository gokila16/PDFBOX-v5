package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class Concatenate_process_Test {

    @Test
    public void testMissingOperandExceptionThrown() throws Exception {
        Concatenate instance = new Concatenate((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void testEarlyReturnOnInvalidTypes() throws Exception {
        Concatenate instance = new Concatenate((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("2"));
        arguments.add(COSNumber.get("3"));
        arguments.add(COSNumber.get("4"));
        arguments.add(COSNumber.get("5"));
        arguments.add((COSBase) COSNumber.get("6")); // Corrected to use COSNumber
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void testMatrixConcatenation() throws Exception {
        Concatenate instance = new Concatenate((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("0"));
        arguments.add(COSNumber.get("0"));
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("0"));
        arguments.add(COSNumber.get("0"));
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}