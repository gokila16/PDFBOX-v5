package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SetNonStrokingDeviceCMYKColor_process_Test {

    @Test
    void processDoesNotProceedWhenColorOperatorsNotProcessed() throws IOException {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
        };
        SetNonStrokingDeviceCMYKColor instance = new SetNonStrokingDeviceCMYKColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processSetsNonStrokingColorSpaceWhenColorOperatorsProcessed() throws IOException {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public org.apache.pdfbox.pdmodel.PDResources getResources() {
                return new org.apache.pdfbox.pdmodel.PDResources() {
                    @Override
                    public PDColorSpace getColorSpace(COSName name) {
                        return PDColorSpace.create((COSBase) null, this, false);
                    }
                };
            }

            @Override
            public org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState getGraphicsState() {
                return new org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState() {
                    @Override
                    public void setNonStrokingColorSpace(PDColorSpace cs) {
                        assertNotNull(cs);
                    }
                };
            }
        };
        SetNonStrokingDeviceCMYKColor instance = new SetNonStrokingDeviceCMYKColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        instance.process(operator, arguments);
    }
}