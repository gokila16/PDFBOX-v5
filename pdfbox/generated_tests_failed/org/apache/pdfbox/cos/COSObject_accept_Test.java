package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSObject_accept_Test
{
    @Test
    void acceptsVisitorWhenObjectIsCOSStringAndNoException() throws IOException
    {
        COSString cosString = new COSString("test");
        COSObject cosObject = new COSObject(cosString);
        final boolean[] visitedCOSString = {false};
        ICOSVisitor visitor = new ICOSVisitor() {
            @Override public void visitFromObject(COSObject cosObject) throws IOException { /* no-op */ }
            @Override public void visitFromString(COSString cosString) throws IOException { visitedCOSString[0] = true; }
            @Override public void visitFromInteger(COSInteger cosInteger) throws IOException { /* no-op */ }
            @Override public void visitFromNull(COSNull cosNull) throws IOException { /* no-op */ }
            @Override public void visitFromStream(COSStream cosStream) throws IOException { /* no-op */ } // Fix: Added missing method
        };
        cosObject.accept(visitor);
        Assertions.assertTrue(visitedCOSString[0]);
    }

    @Test
    void acceptsVisitorWhenObjectIsCOSStringAndVisitorThrowsIOException() throws Exception
    {
        COSString cosString = new COSString("test");
        COSObject cosObject = new COSObject(cosString);
        final IOException expectedException = new IOException("Test exception");
        ICOSVisitor visitor = new ICOSVisitor() {
            @Override public void visitFromObject(COSObject cosObject) throws IOException { /* no-op */ }
            @Override public void visitFromString(COSString cosString) throws IOException { throw expectedException; }
            @Override public void visitFromInteger(COSInteger cosInteger) throws IOException { /* no-op */ }
            @Override public void visitFromNull(COSNull cosNull) throws IOException { /* no-op */ }
            @Override public void visitFromStream(COSStream cosStream) throws IOException { /* no-op */ } // Fix: Added missing method
        };
        Assertions.assertThrows(IOException.class, () -> cosObject.accept(visitor));
    }

    @Test
    void acceptsVisitorWhenObjectIsNullAndNoException() throws IOException
    {
        COSObject cosObject = new COSObject((COSBase) null);
        final boolean[] visitedCOSNull = {false};
        ICOSVisitor visitor = new ICOSVisitor() {
            @Override public void visitFromObject(COSObject cosObject) throws IOException { /* no-op */ }
            @Override public void visitFromString(COSString cosString) throws IOException { /* no-op */ }
            @Override public void visitFromInteger(COSInteger cosInteger) throws IOException { /* no-op */ }
            @Override public void visitFromNull(COSNull cosNull) throws IOException { visitedCOSNull[0] = true; }
            @Override public void visitFromStream(COSStream cosStream) throws IOException { /* no-op */ } // Fix: Added missing method
        };
        cosObject.accept(visitor);
        Assertions.assertTrue(visitedCOSNull[0]);
    }

    @Test
    void acceptsVisitorWhenObjectIsNullAndVisitorThrowsIOException() throws Exception
    {
        COSObject cosObject = new COSObject((COSBase) null);
        final IOException expectedException = new IOException("Test exception");
        ICOSVisitor visitor = new ICOSVisitor() {
            @Override public void visitFromObject(COSObject cosObject) throws IOException { /* no-op */ }
            @Override public void visitFromString(COSString cosString) throws IOException { /* no-op */ }
            @Override public void visitFromInteger(COSInteger cosInteger) throws IOException { /* no-op */ }
            @Override public void visitFromNull(COSNull cosNull) throws IOException { throw expectedException; }
            @Override public void visitFromStream(COSStream cosStream) throws IOException { /* no-op */ } // Fix: Added missing method
        };
        Assertions.assertThrows(IOException.class, () -> cosObject.accept(visitor));
    }
}