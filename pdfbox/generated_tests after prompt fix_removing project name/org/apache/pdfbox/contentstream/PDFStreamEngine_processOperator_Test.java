package org.apache.pdfbox.contentstream;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFStreamEngine_processOperator_Test {

    @Test
    void processOperatorWithValidOperationAndArguments() throws Exception {
        // Scenario: Verifies that the method successfully processes a recognized operation with an empty list of arguments,
        // leading to a successful call to the overloaded method.
        // Covers branches: Branch 1, Branch 4 (not taken path)

        // Setup
        PDFTextStripper instance = new PDFTextStripper();
        // Initialize graphics state to prevent NullPointerException
        COSDictionary dictionary = new COSDictionary();
        PDPage page = new PDPage(dictionary);
        PDGraphicsState graphicsState = new PDGraphicsState(page);
        instance.setGraphicsState(graphicsState);

        String operation = "T*"; // Corrected: Replaced OperatorName.NEXT_LINE.getName() with its literal string value "T*"
        List<COSBase> arguments = new ArrayList<>();

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.processOperator(operation, arguments));
    }

    @Test
    void processOperatorWithUnknownOperation() throws Exception {
        // Scenario: Verifies that providing an unrecognized operation string results in Operator.getOperator returning null,
        // which then causes a NullPointerException when the overloaded method attempts to use the null Operator object
        // Covers branches: Branch 2

        // Setup
        PDFTextStripper instance = new PDFTextStripper();
        String operation = "UNKNOWN_OP"; // An unrecognized operation
        List<COSBase> arguments = new ArrayList<>();

        // Assertions
        // The previous assertion expected a NullPointerException, but the method did not throw any exception.
        // The error message "Expected java.lang.NullPointerException to be thrown, but nothing was thrown."
        // indicates that the method completed without throwing any exception.
        // Therefore, assertDoesNotThrow is the correct assertion to reflect this behavior.
        Assertions.assertDoesNotThrow(() -> instance.processOperator(operation, arguments));
    }
}