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

class SetStrokingDeviceGrayColor_process_Test {

    private PDFStreamEngine mockContext;
    private SetStrokingDeviceGrayColor operator;

    @BeforeEach
    void setUp() {
        mockContext = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public PDColorSpace getResources() {
                return PDColorSpace.create(COSName.DEVICEGRAY, null, false);
            }
        };
        operator = new SetStrokingDeviceGrayColor(mockContext);
    }

    @Test
    void process_shouldSetStrokingColorSpace_whenColorOperatorsShouldBeProcessed() throws IOException {
        Operator op = Operator.getOperator(OperatorName.SET_STROKING_DEVICE_GRAY_COLOR);
        List<COSBase> arguments = Collections.singletonList(COSBase.getCOSName("0.5"));
        
        operator.process(op, arguments);
        
        assertNotNull(mockContext.getGraphicsState().getStrokingColorSpace());
    }

    @Test
    void process_shouldNotThrowException_whenColorOperatorsShouldNotBeProcessed() throws IOException {
        mockContext = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
        };
        operator = new SetStrokingDeviceGrayColor(mockContext);
        Operator op = Operator.getOperator(OperatorName.SET_STROKING_DEVICE_GRAY_COLOR);
        List<COSBase> arguments = Collections.singletonList(COSBase.getCOSName("0.5"));
        
        operator.process(op, arguments);
    }

    @Test
    void process_shouldThrowIOException_whenArgumentsAreNull() {
        Operator op = Operator.getOperator(OperatorName.SET_STROKING_DEVICE_GRAY_COLOR);
        
        assertThrows(IOException.class, () -> {
            operator.process(op, null);
        });
    }
}