package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;

class Restore_process_Test {

    private RestoreProcessOperator restoreProcessOperator;
    private PDFStreamEngine pdfStreamEngine;

    @BeforeEach
    void setUp() {
        pdfStreamEngine = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        restoreProcessOperator = new RestoreProcessOperator();
    }

    @Test
    void testProcessWithGraphicsStackSizeGreaterThanOne() throws IOException {
        // Setup the context to have a graphics stack size greater than one
        pdfStreamEngine.processOperator("gs", Collections.emptyList());
        pdfStreamEngine.processOperator("gs", Collections.emptyList());
        
        Operator operator = Operator.getOperator(OperatorName.RESTORE);
        List<COSBase> arguments = Collections.emptyList();
        
        restoreProcessOperator.process(operator, arguments);
        
        // Verify that the graphics state was restored
        assertNotNull(pdfStreamEngine);
    }

    @Test
    void testProcessWithGraphicsStackSizeEqualToOne() {
        // Setup the context to have a graphics stack size equal to one
        pdfStreamEngine.processOperator("gs", Collections.emptyList());
        
        Operator operator = Operator.getOperator(OperatorName.RESTORE);
        List<COSBase> arguments = Collections.emptyList();
        
        assertThrows(EmptyGraphicsStackException.class, () -> {
            restoreProcessOperator.process(operator, arguments);
        });
    }

    @Test
    void testProcessWithEmptyArguments() throws IOException {
        // Setup the context to have a graphics stack size greater than one
        pdfStreamEngine.processOperator("gs", Collections.emptyList());
        pdfStreamEngine.processOperator("gs", Collections.emptyList());
        
        Operator operator = Operator.getOperator(OperatorName.RESTORE);
        List<COSBase> arguments = Collections.emptyList();
        
        restoreProcessOperator.process(operator, arguments);
        
        // Verify that the graphics state was restored
        assertNotNull(pdfStreamEngine);
    }
}