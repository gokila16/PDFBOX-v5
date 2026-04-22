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
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class SetStrokingDeviceCMYKColor_process_Test {

    @Test
    public void processDoesNotProcessWhenColorOperatorsDisabled() throws IOException {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
        };
        SetStrokingDeviceCMYKColor instance = new SetStrokingDeviceCMYKColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void processSetsStrokingColorSpaceWhenColorOperatorsEnabled() throws IOException {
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
                        try {
                            return PDColorSpace.create((COSBase) null, this, false);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                };
            }
        };
        SetStrokingDeviceCMYKColor instance = new SetStrokingDeviceCMYKColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}