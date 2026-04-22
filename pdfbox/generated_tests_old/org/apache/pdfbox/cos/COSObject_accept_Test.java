package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class COSObject_accept_Test {

    @Test
    void testAcceptWithNonNullObject() throws IOException {
        // Arrange
        COSBase mockCOSBase = Mockito.mock(COSBase.class);
        COSObjectKey key = new COSObjectKey(1); // Create a real instance of COSObjectKey
        COSObject cosObject = new COSObject(mockCOSBase, key); // Use the appropriate constructor
        ICOSVisitor mockVisitor = Mockito.mock(ICOSVisitor.class);

        // Act
        cosObject.accept(mockVisitor);

        // Assert
        verify(mockCOSBase, times(1)).accept(mockVisitor);
    }

    @Test
    void testAcceptWithNullObject() throws IOException {
        // Arrange
        COSObjectKey key = new COSObjectKey(1); // Create a real instance of COSObjectKey
        COSObject cosObject = new COSObject(null, key); // Use the appropriate constructor with null COSBase
        ICOSVisitor mockVisitor = Mockito.mock(ICOSVisitor.class);

        // Act
        cosObject.accept(mockVisitor);

        // Assert
        verify(COSNull.NULL, times(1)).accept(mockVisitor);
    }
}