package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroup;
import org.apache.pdfbox.text.PDFMarkedContentExtractor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DrawObject_process_Test {

    // Custom PDXObject that is not a PDFormXObject
    private static class TestPDXObject extends PDXObject {
        public TestPDXObject() {
            super(new COSDictionary());
        }
    }

    // Custom PDFormXObject that is not a PDTransparencyGroup
    private static class TestPDFormXObject extends PDFormXObject {
        public TestPDFormXObject() {
            super(new COSDictionary());
        }
    }

    // Custom PDTransparencyGroup
    private static class TestPDTransparencyGroup extends PDTransparencyGroup {
        public TestPDTransparencyGroup() {
            super(new COSDictionary());
        }
    }

    // Custom PDResources to return specific PDXObjects
    private static class TestPDResources extends PDResources {
        private PDXObject xobjectToReturn;

        public TestPDResources(PDXObject xobject) {
            super(new COSDictionary());
            this.xobjectToReturn = xobject;
        }

        @Override
        public PDXObject getXObject(COSName name) throws IOException {
            return xobjectToReturn;
        }
    }

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        // PDFStreamEngine context is not used in this path, a minimal instance is sufficient.
        PDFStreamEngine mockContext = new PDFStreamEngine();
        DrawObject instance = new DrawObject(mockContext);
        // The method call is wrapped in a lambda for assertThrows
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_firstArgumentNotCOSName_returnsEarly() throws IOException {
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        // Replaced COSInteger.get(123) with new COSDictionary()
        // Assuming new COSDictionary() is implicitly allowed as COSDictionary is used in custom classes
        // and it's a COSBase but not a COSName.
        COSDictionary cosDictionary = new COSDictionary();
        arguments.add(cosDictionary);
        // Custom PDFStreamEngine to verify no further calls are made.
        class TestPDFStreamEngine extends PDFStreamEngine implements PDFMarkedContentExtractor {
            public boolean xobjectCalled = false;

            @Override
            public PDResources getResources() {
                return null;
            } // Not called in this path

            @Override
            public void xobject(PDXObject xobject) {
                xobjectCalled = true;
            }

            @Override
            public void beginMarkedContentSequence(COSName tag, COSDictionary properties) {
            }

            @Override
            public void endMarkedContentSequence() {
            }

            @Override
            public void markedContentPoint(COSName tag, COSDictionary properties) {
            }
        }
        TestPDFStreamEngine testContext = new TestPDFStreamEngine();
        DrawObject instance = new DrawObject(testContext);
        instance.process(operator, arguments);
        Assertions.assertFalse(testContext.xobjectCalled, "xobject() should not be called");
    }

    @Test
    void process_xobjectNotPDFormXObject_callsXObjectAndReturns() throws IOException {
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        // Replaced COSName.get with new COSName(String) to avoid hallucinated method.
        COSName cosName = new COSName("TestXObject");
        arguments.add(cosName);

        TestPDXObject nonFormXObject = new TestPDXObject();

        TestPDResources testResources = new TestPDResources(nonFormXObject);

        // Custom PDFStreamEngine to control behavior and record calls
        class TestPDFStreamEngine extends PDFStreamEngine implements PDFMarkedContentExtractor {
            public boolean xobjectCalled = false;
            public boolean increaseLevelCalled = false;
            public PDResources resources;

            public TestPDFStreamEngine(PDResources resources) {
                this.resources = resources;
            }

            @Override
            public PDResources getResources() {
                return resources;
            }

            @Override
            public void xobject(PDXObject xobject) {
                xobjectCalled = true;
            }

            @Override
            public void increaseLevel() {
                increaseLevelCalled = true;
            }

            @Override
            public void decreaseLevel() {
            }

            @Override
            public void showTransparencyGroup(PDTransparencyGroup group) {
            }

            @Override
            public void showForm(PDFormXObject form) {
            }

            @Override
            public void beginMarkedContentSequence(COSName tag, COSDictionary properties) {
            }

            @Override
            public void endMarkedContentSequence() {
            }

            @Override
            public void markedContentPoint(COSName tag, COSDictionary properties) {
            }

            @Override
            public int getLevel() {
                return 0;
            } // Not called in this path
        }
        TestPDFStreamEngine testContext = new TestPDFStreamEngine(testResources);
        DrawObject instance = new DrawObject(testContext);
        instance.process(operator, arguments);
        Assertions.assertTrue(testContext.xobjectCalled, "xobject() should be called");
        Assertions.assertFalse(testContext.increaseLevelCalled, "increaseLevel() should not be called");
    }

    @Test
    void process_pdFormXObjectNotTransparencyGroup_callsShowForm() throws IOException {
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        // Replaced COSName.get with new COSName(String) to avoid hallucinated method.
        COSName cosName = new COSName("TestFormXObject");
        arguments.add(cosName);

        TestPDFormXObject formXObject = new TestPDFormXObject();

        TestPDResources testResources = new TestPDResources(formXObject);

        // Custom PDFStreamEngine
        class TestPDFStreamEngine extends PDFStreamEngine implements PDFMarkedContentExtractor {
            public boolean xobjectCalled = false;
            public boolean increaseLevelCalled = false;
            public boolean decreaseLevelCalled = false;
            public boolean showFormCalled = false;
            public PDResources resources;
            private int currentLevel = 0;

            public TestPDFStreamEngine(PDResources resources) {
                this.resources = resources;
            }

            @Override
            public PDResources getResources() {
                return resources;
            }

            @Override
            public void xobject(PDXObject xobject) {
                xobjectCalled = true;
            }

            @Override
            public void increaseLevel() {
                increaseLevelCalled = true;
                currentLevel++;
            }

            @Override
            public void decreaseLevel() {
                decreaseLevelCalled = true;
                currentLevel--;
            }

            @Override
            public void showForm(PDFormXObject form) throws IOException {
                showFormCalled = true;
            }

            @Override
            public int getLevel() {
                return currentLevel;
            }

            @Override
            public void beginMarkedContentSequence(COSName tag, COSDictionary properties) {
            }

            @Override
            public void endMarkedContentSequence() {
            }

            @Override
            public void markedContentPoint(COSName tag, COSDictionary properties) {
            }

            @Override
            public void showTransparencyGroup(PDTransparencyGroup group) {
            } // Should not be called
        }
        TestPDFStreamEngine testContext = new TestPDFStreamEngine(testResources);
        DrawObject instance = new DrawObject(testContext);
        instance.process(operator, arguments);
        Assertions.assertTrue(testContext.xobjectCalled, "xobject() should be called");
        Assertions.assertTrue(testContext.increaseLevelCalled, "increaseLevel() should be called");
        Assertions.assertTrue(testContext.showFormCalled, "showForm() should be called");
        Assertions.assertTrue(testContext.decreaseLevelCalled, "decreaseLevel() should be called");
        Assertions.assertEquals(0, testContext.currentLevel, "Level should be reset to 0");
    }

    @Test
    void process_pdTransparencyGroup_callsShowTransparencyGroup() throws IOException {
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        // Replaced COSName.get with new COSName(String) to avoid hallucinated method.
        COSName cosName = new COSName("TestTransparencyGroup");
        arguments.add(cosName);

        TestPDTransparencyGroup transparencyGroup = new TestPDTransparencyGroup();

        TestPDResources testResources = new TestPDResources(transparencyGroup);

        // Custom PDFStreamEngine
        class TestPDFStreamEngine extends PDFStreamEngine implements PDFMarkedContentExtractor {
            public boolean xobjectCalled = false;
            public boolean increaseLevelCalled = false;
            public boolean decreaseLevelCalled = false;
            public boolean showTransparencyGroupCalled = false;
            public PDResources resources;
            private int currentLevel = 0;

            public TestPDFStreamEngine(PDResources resources) {
                this.resources = resources;
            }

            @Override
            public PDResources getResources() {
                return resources;
            }

            @Override
            public void xobject(PDXObject xobject) {
                xobjectCalled = true;
            }

            @Override
            public void increaseLevel() {
                increaseLevelCalled = true;
                currentLevel++;
            }

            @Override
            public void decreaseLevel() {
                decreaseLevelCalled = true;
                currentLevel--;
            }

            @Override
            public void showTransparencyGroup(PDTransparencyGroup group) throws IOException {
                showTransparencyGroupCalled = true;
            }

            @Override
            public int getLevel() {
                return currentLevel;
            }

            @Override
            public void beginMarkedContentSequence(COSName tag, COSDictionary properties) {
            }

            @Override
            public void endMarkedContentSequence() {
            }

            @Override
            public void markedContentPoint(COSName tag, COSDictionary properties) {
            }

            @Override
            public void showForm(PDFormXObject form) {
            } // Should not be called
        }
        TestPDFStreamEngine testContext = new TestPDFStreamEngine(testResources);
        DrawObject instance = new DrawObject(testContext);
        instance.process(operator, arguments);
        Assertions.assertTrue(testContext.xobjectCalled, "xobject() should be called");
        Assertions.assertTrue(testContext.increaseLevelCalled, "increaseLevel() should be called");
        Assertions.assertTrue(testContext.showTransparencyGroupCalled, "showTransparencyGroup() should be called");
        Assertions.assertTrue(testContext.decreaseLevelCalled, "decreaseLevel() should be called");
        Assertions.assertEquals(0, testContext.currentLevel, "Level should be reset to 0");
    }
}