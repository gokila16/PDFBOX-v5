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

class SetStrokingColorSpace_process_Test {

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
                return PDColorSpace.create(COSName.getPDFName("DeviceRGB"), null, false);
            }
        };
        operatorProcessor = new OperatorProcessor(mockContext) {
            @Override
            public PDFStreamEngine getContext() {
                return mockContext;
            }
        };
    }

    @Test
    void testProcessWithValidCOSName() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSName.getPDFName("DeviceRGB"));
        operatorProcessor.process(new Operator(OperatorName.getOperator("SetStrokingColorSpace")), arguments);
        assertNotNull(mockContext.getGraphicsState().getStrokingColorSpace());
    }

    @Test
    void testProcessWithEmptyArguments() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        operatorProcessor.process(new Operator(OperatorName.getOperator("SetStrokingColorSpace")), arguments);
        assertNull(mockContext.getGraphicsState().getStrokingColorSpace());
    }

    @Test
    void testProcessWithNonCOSNameArgument() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSBase() {});
        operatorProcessor.process(new Operator(OperatorName.getOperator("SetStrokingColorSpace")), arguments);
        assertNull(mockContext.getGraphicsState().getStrokingColorSpace());
    }
}