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

public class SetStrokingDeviceGrayColor_process_Test {

    // The SetStrokingDeviceGrayColor class itself is assumed to be available on the classpath
    // for these tests to compile and run. Its implementation of the process method is provided
    // in the problem description, but the class definition is not part of this output.

    @Test
    void process_nullContext_throwsNullPointerException() {
        PDFStreamEngine context = (PDFStreamEngine) null;
        // Assuming SetStrokingDeviceGrayColor has a constructor that takes PDFStreamEngine
        SetStrokingDeviceGrayColor instance = new SetStrokingDeviceGrayColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}