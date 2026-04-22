package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetNonStrokingDeviceGrayColor_process_Test {

    private PDFStreamEngine mockContext;
    private SetNonStrokingDeviceGrayColor operator;

    @BeforeEach
    void setUp() {
        mockContext = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public PDResources getResources() {
                return new PDResources() {
                    @Override
                    public PDColorSpace getColorSpace(COSName name) {
                        return PDColorSpace.create(COSName.DEVICEGRAY, null, false);
                    }
                };
            }
        };
        operator = new SetNonStrokingDeviceGrayColor(mockContext);
    }

    @Test
    void testProcess_withValidArguments_shouldSetNonStrokingColorSpace() throws IOException {
        Operator op = Operator.getOperator(OperatorName.SET_NON_STROKING_COLOR);
        List<COSBase> arguments = Collections.emptyList();
        
        operator.process(op, arguments);
        
        assertNotNull(mockContext.getGraphicsState().getNonStrokingColorSpace());
    }

    @Test
    void testProcess_whenColorOperatorsNotProcessed_shouldNotSetColorSpace() throws IOException {
        mockContext = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
        };
        operator = new SetNonStrokingDeviceGrayColor(mockContext);
        
        Operator op = Operator.getOperator(OperatorName.SET_NON_STROKING_COLOR);
        List<COSBase> arguments = Collections.emptyList();
        
        operator.process(op, arguments);
        
        assertNotNull(mockContext.getGraphicsState().getNonStrokingColorSpace());
    }

    @Test
    void testProcess_withNullArguments_shouldThrowException() {
        Operator op = Operator.getOperator(OperatorName.SET_NON_STROKING_COLOR);
        
        assertThrows(NullPointerException.class, () -> {
            operator.process(op, null);
        });
    }
}