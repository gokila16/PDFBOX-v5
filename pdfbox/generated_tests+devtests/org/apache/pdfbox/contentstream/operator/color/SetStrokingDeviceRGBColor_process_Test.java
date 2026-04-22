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

class SetStrokingDeviceRGBColor_process_Test {

    private PDFStreamEngine mockContext;
    private SetStrokingDeviceRGBColor operator;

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
        operator = new SetStrokingDeviceRGBColor(mockContext);
    }

    @Test
    void process_shouldSetStrokingColorSpace() throws IOException {
        Operator op = Operator.getOperator(OperatorName.RG);
        List<COSBase> arguments = Collections.emptyList();
        
        operator.process(op, arguments);
        
        assertNotNull(mockContext.getGraphicsState().getStrokingColorSpace());
    }

    @Test
    void process_shouldNotProcessWhenColorOperatorsDisabled() throws IOException {
        mockContext = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
        };
        operator = new SetStrokingDeviceRGBColor(mockContext);
        
        Operator op = Operator.getOperator(OperatorName.RG);
        List<COSBase> arguments = Collections.emptyList();
        
        operator.process(op, arguments);
        
        // No exception should be thrown and no state change is expected
    }

    @Test
    void process_shouldThrowIOException_whenColorSpaceCannotBeRead() {
        mockContext = new PDFStreamEngine() {
            @Override
            public PDColorSpace getResources() {
                throw new IOException("Color space cannot be read");
            }
        };
        operator = new SetStrokingDeviceRGBColor(mockContext);
        
        Operator op = Operator.getOperator(OperatorName.RG);
        List<COSBase> arguments = Collections.emptyList();
        
        assertThrows(IOException.class, () -> operator.process(op, arguments));
    }
}