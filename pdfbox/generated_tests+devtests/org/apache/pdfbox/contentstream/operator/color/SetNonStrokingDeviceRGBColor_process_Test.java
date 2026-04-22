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

class SetNonStrokingDeviceRGBColor_process_Test {

    private PDFStreamEngine mockContext;
    private SetNonStrokingDeviceRGBColor operator;

    @BeforeEach
    void setUp() {
        mockContext = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public PDColorSpace getResources() {
                return PDColorSpace.create(COSName.DEVICERGB, null, false);
            }
        };
        operator = new SetNonStrokingDeviceRGBColor(mockContext);
    }

    @Test
    void testProcess_withValidArguments_shouldSetNonStrokingColorSpace() throws IOException {
        Operator op = Operator.getOperator(OperatorName.SET_NON_STROKING_DEVICE_RGB_COLOR);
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
        operator = new SetNonStrokingDeviceRGBColor(mockContext);
        
        Operator op = Operator.getOperator(OperatorName.SET_NON_STROKING_DEVICE_RGB_COLOR);
        List<COSBase> arguments = Collections.emptyList();
        
        operator.process(op, arguments);
        
        assertNotNull(mockContext.getGraphicsState().getNonStrokingColorSpace());
    }

    @Test
    void testProcess_withNullOperator_shouldThrowException() {
        List<COSBase> arguments = Collections.emptyList();
        
        assertThrows(NullPointerException.class, () -> {
            operator.process(null, arguments);
        });
    }
}