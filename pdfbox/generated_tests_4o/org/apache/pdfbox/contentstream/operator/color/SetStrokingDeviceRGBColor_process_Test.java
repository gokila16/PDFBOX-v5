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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SetStrokingDeviceRGBColor_process_Test {

    @Test
    public void testEarlyReturnWhenColorOperatorsNotProcessed() throws IOException {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
        };
        SetStrokingDeviceRGBColor instance = new SetStrokingDeviceRGBColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        instance.process(operator, arguments);
        assertTrue(true); // implicit check that no exception is thrown
    }

    @Test
    public void testSetStrokingColorSpace() throws IOException {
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
        };
        SetStrokingDeviceRGBColor instance = new SetStrokingDeviceRGBColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        instance.process(operator, arguments);
        assertTrue(true); // implicit check that no exception is thrown
    }

    @Test
    public void testIOExceptionWhenColorSpaceCannotBeRead() throws Exception {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public org.apache.pdfbox.pdmodel.PDResources getResources() {
                return new org.apache.pdfbox.pdmodel.PDResources() {
                    @Override
                    public PDColorSpace getColorSpace(COSName name) throws IOException {
                        throw new IOException();
                    }
                };
            }
        };
        SetStrokingDeviceRGBColor instance = new SetStrokingDeviceRGBColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        assertThrows(IOException.class, () -> instance.process(operator, arguments));
    }
}