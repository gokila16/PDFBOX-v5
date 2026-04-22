package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSObject_accept_Test {

    @Test
    public void happyPathTest() throws IOException {
        ICOSVisitor visitor = new ICOSVisitor() {
            @Override
            public void visit(COSBase cosBase) {
                // Mock implementation
            }

            @Override
            public void visitFromString(COSString cosString) {
                // Mock implementation
            }
        };
        COSBase cosBase = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                visitor.visit(this);
            }
        };
        Assertions.assertDoesNotThrow(() -> cosBase.accept(visitor));
    }

    @Test
    public void nullObjectTest() throws IOException {
        ICOSVisitor visitor = new ICOSVisitor() {
            @Override
            public void visit(COSBase cosBase) {
                // Mock implementation
            }

            @Override
            public void visitFromString(COSString cosString) {
                // Mock implementation
            }
        };
        Assertions.assertDoesNotThrow(() -> COSNull.NULL.accept(visitor));
    }

    @Test
    public void ioExceptionTest() throws IOException {
        ICOSVisitor visitor = new ICOSVisitor() {
            @Override
            public void visit(COSBase cosBase) throws IOException {
                throw new IOException("Mock IOException");
            }

            @Override
            public void visitFromString(COSString cosString) {
                // Mock implementation
            }
        };
        COSBase cosBase = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                visitor.visit(this);
            }
        };
        Assertions.assertThrows(IOException.class, () -> cosBase.accept(visitor));
    }
}