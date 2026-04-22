package org.apache.pdfbox.contentstream.operator.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;

public class ShowTextLine_process_Test {

    // Helper class to simulate PDFStreamEngine behavior for testing purposes.
    // This is defined as a static nested class to adhere to the "single file output"
    // requirement while enabling a compilable and functional test.
    static class TestPDFStreamEngine extends PDFStreamEngine {
        // The original error indicated that OperatorName.NEXT_LINE and OperatorName.SHOW_TEXT
        // were being treated as String variables, and OperatorName.get(String) did not exist.
        // This implies that the test should track String operator names directly.
        List<String> calledOperators = new ArrayList<>();
        boolean throwIOExceptionOnNextLine = false;
        boolean throwIOExceptionOnShowText = false;

        // Assuming PDFStreamEngine has an accessible no-arg constructor for testing,
        // or that calling super() is sufficient for the test context.
        // In a typical PDFBox setup, PDFStreamEngine constructors often require a PDPage.
        // For this isolated test, we proceed with a simplified constructor path.
        public TestPDFStreamEngine() throws IOException {
            super(); // Calls a protected no-arg constructor if available, or a simplified one for testing.
        }

        void setThrowIOExceptionOnNextLine(boolean value) {
            this.throwIOExceptionOnNextLine = value;
        }

        void setThrowIOExceptionOnShowText(boolean value) {
            this.throwIOExceptionOnShowText = value;
        }

        @Override
        public void processOperator(String operation, List<COSBase> arguments) throws IOException {
            // The original error indicated OperatorName.get(String) does not exist.
            // We store the operation string directly.
            calledOperators.add(operation);
            // The original error indicated OperatorName.NEXT_LINE.getName() was invalid,
            // suggesting OperatorName.NEXT_LINE is already a String.
            if (operation.equals(OperatorName.NEXT_LINE) && throwIOExceptionOnNextLine) {
                throw new IOException("Simulated IOException for NEXT_LINE");
            }
            // Same for SHOW_TEXT
            if (operation.equals(OperatorName.SHOW_TEXT) && throwIOExceptionOnShowText) {
                throw new IOException("Simulated IOException for SHOW_TEXT");
            }
            // Other operators would just be recorded without throwing
        }
    }

    @Test
    void process_callsBothOperatorsSuccessfully() throws IOException {
        // Setup
        TestPDFStreamEngine testContext = new TestPDFStreamEngine();
        // Assuming ShowTextLine has a constructor that takes PDFStreamEngine
        ShowTextLine instance = new ShowTextLine(testContext);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>(); // Using raw type as per plan

        // Method calls
        instance.process(operator, arguments);

        // Assertions
        Assertions.assertEquals(2, testContext.calledOperators.size());
        // Assertions now compare String with String, as calledOperators stores Strings
        Assertions.assertEquals(OperatorName.NEXT_LINE, testContext.calledOperators.get(0));
        Assertions.assertEquals(OperatorName.SHOW_TEXT, testContext.calledOperators.get(1));
    }

    @Test
    void process_throwsIOExceptionWhenFirstOperatorFails() throws IOException {
        // Setup
        TestPDFStreamEngine testContext = new TestPDFStreamEngine();
        testContext.setThrowIOExceptionOnNextLine(true);
        ShowTextLine instance = new ShowTextLine(testContext);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>(); // Using raw type as per plan

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> instance.process(operator, arguments));

        // Assertions after assertThrows
        Assertions.assertEquals(1, testContext.calledOperators.size());
        Assertions.assertEquals(OperatorName.NEXT_LINE, testContext.calledOperators.get(0));
    }

    @Test
    void process_throwsIOExceptionWhenSecondOperatorFails() throws IOException {
        // Setup
        TestPDFStreamEngine testContext = new TestPDFStreamEngine();
        testContext.setThrowIOExceptionOnShowText(true);
        ShowTextLine instance = new ShowTextLine(testContext);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>(); // Using raw type as per plan

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> instance.process(operator, arguments));

        // Assertions after assertThrows
        Assertions.assertEquals(2, testContext.calledOperators.size());
        Assertions.assertEquals(OperatorName.NEXT_LINE, testContext.calledOperators.get(0));
        Assertions.assertEquals(OperatorName.SHOW_TEXT, testContext.calledOperators.get(1));
    }

    @Test
    void process_throwsNullPointerExceptionWhenContextIsNull() {
        // Setup
        // Rule 9: NEVER pass bare null to an overloaded method — cast it as specified in the plan.
        ShowTextLine instance = new ShowTextLine((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>(); // Using raw type as per plan

        // Method calls & Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
        // No further assertions needed as per plan.
    }
}