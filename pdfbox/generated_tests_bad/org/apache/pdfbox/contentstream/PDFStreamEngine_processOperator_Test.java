import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.PDPage; // Added import for PDPage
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
        // Root cause: The PDFTextStripper's internal graphics state is null, leading to a NullPointerException
        // when a real operator like "T*" tries to access it.
        // Fix: Initialize the PDFTextStripper's internal state by processing a dummy page.
        // This ensures that getGraphicsState() does not return null.
        instance.