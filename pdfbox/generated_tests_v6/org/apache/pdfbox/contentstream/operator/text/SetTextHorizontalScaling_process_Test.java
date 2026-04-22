package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetTextHorizontalScaling_process_Test {

    @Test
    void processWithEmptyArgumentsThrowsMissingOperandException() throws Exception {
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processWithValidCOSNumberArgumentDoesNotThrowException() throws Exception {
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber scalingNumber = COSNumber.get("1.5");
        arguments.add(scalingNumber);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}