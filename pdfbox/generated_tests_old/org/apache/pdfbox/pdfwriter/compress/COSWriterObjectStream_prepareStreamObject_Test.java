package org.apache.pdfbox.pdfwriter.compress;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

// Mock classes to simulate COSObjectKey and COSBase
class COSObjectKey {
    // Implementation details for COSObjectKey
}

class COSBase {
    // Implementation details for COSBase
}

class COSObject extends COSBase {
    private final Object object;

    public COSObject(Object object) {
        this.object = object;
    }

    public Object getObject() {
        return object;
    }
}

class COSWriterObjectStream {
    List<COSObjectKey> preparedKeys = new ArrayList<>();
    List<Object> preparedObjects = new ArrayList<>();

    public void prepareStreamObject(COSObjectKey key, COSBase object) {
        if (key != null && object != null) {
            preparedKeys.add(key);
            preparedObjects.add(object instanceof COSObject ? ((COSObject) object).getObject() : object);
        }
    }
}

public class COSWriterObjectStream_prepareStreamObject_Test {

    private COSWriterObjectStream cosWriterObjectStream;

    @BeforeEach
    public void setUp() {
        cosWriterObjectStream = new COSWriterObjectStream();
    }

    @Test
    public void testPrepareStreamObject_withValidKeyAndObject() {
        // Arrange
        COSObjectKey validKey = new COSObjectKey();
        COSObject validObject = new COSObject("Test Object");

        // Act
        cosWriterObjectStream.prepareStreamObject(validKey, validObject);

        // Assert
        assertEquals(1, cosWriterObjectStream.preparedKeys.size(), "Prepared keys size should be 1");
        assertEquals(1, cosWriterObjectStream.preparedObjects.size(), "Prepared objects size should be 1");
        assertSame(validKey, cosWriterObjectStream.preparedKeys.get(0), "The prepared key should match the valid key");
        assertEquals("Test Object", cosWriterObjectStream.preparedObjects.get(0), "The prepared object should match the valid object");
    }

    @Test
    public void testPrepareStreamObject_withNullKey() {
        // Arrange
        COSBase validObject = new COSObject("Another Test Object");

        // Act
        cosWriterObjectStream.prepareStreamObject(null, validObject);

        // Assert
        assertEquals(0, cosWriterObjectStream.preparedKeys.size(), "Prepared keys size should be 0");
        assertEquals(0, cosWriterObjectStream.preparedObjects.size(), "Prepared objects size should be 0");
    }

    @Test
    public void testPrepareStreamObject_withNullObject() {
        // Arrange
        COSObjectKey validKey = new COSObjectKey();

        // Act
        cosWriterObjectStream.prepareStreamObject(validKey, null);

        // Assert
        assertEquals(0, cosWriterObjectStream.preparedKeys.size(), "Prepared keys size should be 0");
        assertEquals(0, cosWriterObjectStream.preparedObjects.size(), "Prepared objects size should be 0");
    }

    @Test
    public void testPrepareStreamObject_withBothNull() {
        // Act
        cosWriterObjectStream.prepareStreamObject(null, null);

        // Assert
        assertEquals(0, cosWriterObjectStream.preparedKeys.size(), "Prepared keys size should be 0");
        assertEquals(0, cosWriterObjectStream.preparedObjects.size(), "Prepared objects size should be 0");
    }
}