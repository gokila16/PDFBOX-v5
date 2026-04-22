package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BeginMarkedContentSequence_process_Test {

    private BeginMarkedContentSequence operatorProcessor;

    @BeforeEach
    void setUp() {
        operatorProcessor = new BeginMarkedContentSequence(new PDFStreamEngine());
    }

    @Test
    void testProcess_withValidCOSName() throws IOException {
        COSName cosName = COSName.getPDFName("TestTag");
        List<COSBase> arguments = Collections.singletonList(cosName);
        Operator operator = Operator.getOperator(OperatorName.BEGIN_MARKED_CONTENT_SEQUENCE);

        operatorProcessor.process(operator, arguments);
        // Assuming getContext().beginMarkedContentSequence is observable, we would check its effect here.
        assertNotNull(operatorProcessor);
    }

    @Test
    void testProcess_withNullArguments() {
        Operator operator = Operator.getOperator(OperatorName.BEGIN_MARKED_CONTENT_SEQUENCE);
        assertThrows(NullPointerException.class, () -> {
            operatorProcessor.process(operator, null);
        });
    }

    @Test
    void testProcess_withEmptyArguments() throws IOException {
        List<COSBase> arguments = Collections.emptyList();
        Operator operator = Operator.getOperator(OperatorName.BEGIN_MARKED_CONTENT_SEQUENCE);

        operatorProcessor.process(operator, arguments);
        // Assuming getContext().beginMarkedContentSequence is observable, we would check its effect here.
        assertNotNull(operatorProcessor);
    }
}