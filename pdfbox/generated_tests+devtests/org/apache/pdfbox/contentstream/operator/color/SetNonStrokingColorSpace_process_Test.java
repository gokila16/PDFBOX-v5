package org.apache.pdfbox.contentstream.operator.color;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SetNonStrokingColorSpace_process_Test {

    private PDFStreamEngine mockContext;
    private OperatorProcessor operatorProcessor;

    @BeforeEach
    void setUp() {
        mockContext = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public PDColorSpace getResources() {
                return new PDColorSpace() {
                    @Override
                    public PDColorSpace getColorSpace(COSName name) {
                        return this; // Mocking behavior
                    }
                };
            }
        };
        operatorProcessor = new OperatorProcessor(mockContext) {
            @Override
            public String getName() {
                return OperatorName.SET_NON_STROKING_COLOR_SPACE;
            }
        };
    }

    @Test
    void testProcessWithValidCOSName() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSName.getPDFName("ColorSpaceName"));
        operatorProcessor.process(new Operator(OperatorName.SET_NON_STROKING_COLOR_SPACE), arguments);
        assertNotNull(mockContext.getGraphicsState().getNonStrokingColorSpace());
    }

    @Test
    void testProcessWithEmptyArguments() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        operatorProcessor.process(new Operator(OperatorName.SET_NON_STROKING_COLOR_SPACE), arguments);
        assertNull(mockContext.getGraphicsState().getNonStrokingColorSpace());
    }

    @Test
    void testProcessWithNonCOSName() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSBase() {}); // Adding a non-COSName object
        operatorProcessor.process(new Operator(OperatorName.SET_NON_STROKING_COLOR_SPACE), arguments);
        assertNull(mockContext.getGraphicsState().getNonStrokingColorSpace());
    }
}