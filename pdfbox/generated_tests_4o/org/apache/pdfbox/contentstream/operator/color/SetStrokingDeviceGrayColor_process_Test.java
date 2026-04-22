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
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class SetStrokingDeviceGrayColor_process_Test {

    @Test
    public void processDoesNotProceedWhenColorOperatorsNotProcessed() throws IOException {
        SetStrokingDeviceGrayColor instance = new SetStrokingDeviceGrayColor((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
        };
        
        instance.process(operator, arguments);
    }

    @Test
    public void processContinuesWhenColorOperatorsProcessed() throws IOException {
        SetStrokingDeviceGrayColor instance = new SetStrokingDeviceGrayColor((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public PDResources getResources() {
                return new PDResources() {
                    @Override
                    public PDColorSpace getColorSpace(COSName name) {
                        return new PDColorSpace() {
                            @Override
                            public String getName() {
                                return COSName.DEVICEGRAY.getName();
                            }

                            @Override
                            public WritableRaster toRawImage(WritableRaster raster) {
                                return raster;
                            }
                        };
                    }
                };
            }
        };
        
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void processThrowsIOException() throws Exception {
        SetStrokingDeviceGrayColor instance = new SetStrokingDeviceGrayColor((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return true;
            }

            @Override
            public void processOperator(String operator, List<COSBase> arguments) throws IOException {
                throw new IOException("Test exception");
            }
        };
        
        assertThrows(IOException.class, () -> instance.process(operator, arguments));
    }
}