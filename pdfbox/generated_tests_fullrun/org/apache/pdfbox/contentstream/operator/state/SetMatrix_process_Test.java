package org.apache.pdfbox.contentstream.operator.state;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

// Assuming SetMatrix and its superclass OperatorProcessor are available in the classpath
// and SetMatrix has a constructor SetMatrix(PDFStreamEngine context)
// and OperatorProcessor has a protected method checkArrayTypesClass(List<?> arguments, Class<?> type)
// and OperatorProcessor has a protected method getContext() which returns PDFStreamEngine
// and PDFStreamEngine has a method setTextMatrix(Matrix matrix)
// For the purpose of this test, PDFStreamEngine is not imported as it's only used as a constructor argument (null)
// and its methods are called on a null reference, leading to NPE.

class SetMatrix_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenTooFewArguments() throws Exception {
        SetMatrix instance = new SetMatrix(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("2"));
        arguments.add(COSNumber.get("3"));
        arguments.add(COSNumber.get("4"));
        arguments.add(COSNumber.get("5"));
        
        assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processReturnsWhenArgumentsAreNotAllCOSNumbers() throws Exception {
        SetMatrix instance = new SetMatrix(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("2"));
        arguments.add(COSNumber.get("3"));
        arguments.add(COSNumber.get("4"));
        arguments.add(COSNumber.get("5"));
        arguments.add(new COSBase() { @Override public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws java.io.IOException { /* no-op */ } }); // A non-COSNumber object
        
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNullAndArgumentsAreValid() throws Exception {
        SetMatrix instance = new SetMatrix(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1.0"));
        arguments.add(COSNumber.get("2.0"));
        arguments.add(COSNumber.get("3.0"));
        arguments.add(COSNumber.get("4.0"));
        arguments.add(COSNumber.get("5.0"));
        arguments.add(COSNumber.get("6.0"));
        
        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}