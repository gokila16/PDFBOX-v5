package org.apache.pdfbox.contentstream.operator.color;

import org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;

public class SetNonStrokingDeviceCMYKColor_process_Test {

    static class TestPDFStreamEngine extends PDFStreamEngine {
        public boolean shouldProcessColorOperatorsResult = true;
        public boolean isShouldProcessColorOperatorsCalled = false;
        public TestPDResources testResources;
        public boolean getResourcesCalled = false;
        public TestPDGraphicsState testGraphicsState;
        public boolean getGraphicsStateCalled = false;

        public TestPDFStreamEngine() throws IOException {
            super();
            this.testResources = new TestPDResources();
            this.testGraphicsState = new TestPDGraphicsState();
        }

        @Override
        public boolean isShouldProcessColorOperators() {
            isShouldProcessColorOperatorsCalled = true;
            return shouldProcessColorOperatorsResult;
        }

        @Override
        public PDResources getResources() {
            getResourcesCalled = true;
            return testResources;
        }

        @Override
        public PDGraphicsState getGraphicsState() {
            getGraphicsStateCalled = true;
            return testGraphicsState;
        }
    }

    static class TestPDResources extends PDResources {
        public boolean getColorSpaceCalled = false;
        public COSName getColorSpaceArg = null;
        public PDColorSpace colorSpaceToReturn = null;

        public TestPDResources() throws IOException {
            super();
        }

        @Override
        public PDColorSpace getColorSpace(COSName name) throws IOException {
            getColorSpaceCalled = true;
            getColorSpaceArg = name;
            if (colorSpaceToReturn == null) {
                colorSpaceToReturn = PDColorSpace.create(COSName.DEVICECMYK, this, false);
            }
            return colorSpaceToReturn;
        }
    }

    static class TestPDGraphicsState extends PDGraphicsState {
        public boolean setNonStrokingColorSpaceCalled = false;
        public PDColorSpace setNonStrokingColorSpaceArg = null;

        public TestPDGraphicsState() {
            super();
        }

        @Override
        public void setNonStrokingColorSpace(PDColorSpace cs) {
            setNonStrokingColorSpaceCalled = true;
            setNonStrokingColorSpaceArg = cs;
        }
    }

    @Test
    void shouldReturnEarlyWhenColorOperatorsShouldNotBeProcessed() throws IOException {
        // Setup:
        TestPDFStreamEngine testContext = new TestPDFStreamEngine();
        testContext.shouldProcessColorOperatorsResult = false;
        SetNonStrokingDeviceCMYKColor instance = new SetNonStrokingDeviceCMYKColor(testContext);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Method calls:
        instance.process(operator, arguments);

        // Assertions:
        assertTrue(testContext.isShouldProcessColorOperatorsCalled);
        assertFalse(testContext.getResourcesCalled);
        assertFalse(testContext.getGraphicsStateCalled);
        assertFalse(testContext.testResources.getColorSpaceCalled);
        assertFalse(testContext.testGraphicsState.setNonStrokingColorSpaceCalled);
    }

    @Test
    void shouldSetNonStrokingColorSpaceWhenColorOperatorsShouldBeProcessed() throws IOException {
        // Setup:
        TestPDFStreamEngine testContext = new TestPDFStreamEngine();
        testContext.shouldProcessColorOperatorsResult = true;
        SetNonStrokingDeviceCMYKColor instance = new SetNonStrokingDeviceCMYKColor(testContext);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        PDColorSpace expectedColorSpace = PDColorSpace.create(COSName.DEVICECMYK, testContext.testResources, false);
        testContext.testResources.colorSpaceToReturn = expectedColorSpace; // Ensure the mock returns the expected instance

        // Method calls:
        instance.process(operator, arguments);

        // Assertions:
        assertTrue(testContext.isShouldProcessColorOperatorsCalled);
        assertTrue(testContext.getResourcesCalled);
        assertTrue(testContext.testResources.getColorSpaceCalled);
        assertSame(COSName.DEVICECMYK, testContext.testResources.getColorSpaceArg);
        assertTrue(testContext.getGraphicsStateCalled);
        assertTrue(testContext.testGraphicsState.setNonStrokingColorSpaceCalled);
        assertSame(expectedColorSpace, testContext.testGraphicsState.setNonStrokingColorSpaceArg);
    }
}