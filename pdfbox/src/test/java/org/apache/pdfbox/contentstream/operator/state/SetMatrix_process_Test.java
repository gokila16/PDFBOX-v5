package org.apache.pdfbox.contentstream.operator.state;

import org.junit.jupiter.api.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.util.Matrix;

class SetMatrix_process_Test {

    // The SetMatrix class is assumed to exist in the same package or be imported.
    // For compilation, we refer to it as a type.
    // It is expected to have a constructor like SetMatrix(PDFStreamEngine context)
    // and a public void process(Operator operator, List<COSBase> arguments) method.
    // It also implicitly uses methods like checkArrayTypesClass and interacts with PDFStreamEngine's context.

    @Test
    void processThrowsMissingOperandExceptionWhenArgumentsLessThanSix() throws Exception {
        // Setup:
        SetMatrix instance = new SetMatrix(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("2"));
        arguments.add(COSNumber.get("3"));
        arguments.add(COSNumber.get("4"));
        arguments.add(COSNumber.get("5"));

        // Method calls & Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processReturnsEarlyWhenArgumentsContainNonCOSNumber() throws Exception {
        // Setup:
        SetMatrix instance = new SetMatrix(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1.0"));
        arguments.add(COSNumber.get("2.0"));
        arguments.add(COSNumber.get("3.0"));
        arguments.add(COSNumber.get("4.0"));
        arguments.add(COSNumber.get("5.0"));
        arguments.add(new COSBase() {}); // A non-COSNumber COSBase

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNullAndArgumentsAreValid() throws Exception {
        // Setup:
        SetMatrix instance = new SetMatrix(null); // PDFStreamEngine is null
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1.0"));
        arguments.add(COSNumber.get("2.0"));
        arguments.add(COSNumber.get("3.0"));
        arguments.add(COSNumber.get("4.0"));
        arguments.add(COSNumber.get("5.0"));
        arguments.add(COSNumber.get("6.0"));

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}