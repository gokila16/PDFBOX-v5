package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DrawObject_process_Test
{
    @Test
    void process_emptyArguments_throwsMissingOperandException()
    {
        // Setup:
        DrawObject instance = new DrawObject((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_firstArgumentIsCOSName_throwsNullPointerException()
    {
        // Setup:
        DrawObject instance = new DrawObject((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSName cosName = new COSName("TestName"); // Assuming COSName can be constructed for test data
        arguments.add(cosName);

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}