package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
// The class BeginMarkedContentSequence is the subject under test.
// The compiler error "cannot find symbol: class BeginMarkedContentSequence" indicates it's not found.
// Assuming it resides in the same package as the test, an explicit import is added to resolve the compilation error.
import org.apache.pdfbox.contentstream.operator.markedcontent.BeginMarkedContentSequence;

public class BeginMarkedContentSequence_process_Test {

    @Test
    void processThrowsNullPointerExceptionWithEmptyArguments() throws Exception {
        // Fix: Cast null to PDFStreamEngine as per rule #7.
        BeginMarkedContentSequence instance = new BeginMarkedContentSequence((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processThrowsNullPointerExceptionWithNullArgumentsInList() throws Exception {
        // Fix: Cast null to PDFStreamEngine as per rule #7.
        BeginMarkedContentSequence instance = new BeginMarkedContentSequence((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(null);

        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processThrowsNullPointerExceptionWithNullOperator() throws Exception {
        // Fix: Cast null to PDFStreamEngine as per rule #7.
        BeginMarkedContentSequence instance = new BeginMarkedContentSequence((PDFStreamEngine) null);
        List arguments = new ArrayList<>();

        // Fix: Cast null to Operator as per rule #7.
        Assertions.assertThrows(NullPointerException.class, () -> instance.process((Operator) null, arguments));
    }
}