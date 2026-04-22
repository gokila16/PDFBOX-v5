package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Mock class for XReferenceEntry to simulate behavior
class XReferenceEntry {
    private final XRefKey referencedKey;

    public XReferenceEntry(int number) {
        this.referencedKey = new XRefKey(number);
    }

    public XRefKey getReferencedKey() {
        return referencedKey;
    }
}

class XRefKey {
    private final int number;

    public XRefKey(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }
}

// Class under test
class PDFXRefStream {
    private final Set<Integer> objectNumbers = new HashSet<>();
    private final List<XReferenceEntry> streamData = new ArrayList<>();

    public void addEntry(XReferenceEntry entry) {
        if (objectNumbers.contains(entry.getReferencedKey().getNumber())) {
            return;
        }
        objectNumbers.add(entry.getReferencedKey().getNumber());
        streamData.add(entry);
    }

    public List<XReferenceEntry> getStreamData() {
        return streamData;
    }
}

// Test class
public class PDFXRefStream_addEntry_Test {
    private PDFXRefStream pdfXRefStream;

    @BeforeEach
    public void setUp() {
        pdfXRefStream = new PDFXRefStream();
    }

    @Test
    public void testAddEntry_NewEntry_ShouldBeAdded() {
        // Arrange
        XReferenceEntry newEntry = new XReferenceEntry(1);

        // Act
        pdfXRefStream.addEntry(newEntry);

        // Assert
        assertEquals(1, pdfXRefStream.getStreamData().size(), "The entry should be added to the stream data.");
        assertSame(newEntry, pdfXRefStream.getStreamData().get(0), "The added entry should be the same as the new entry.");
    }

    @Test
    public void testAddEntry_DuplicateEntry_ShouldNotBeAdded() {
        // Arrange
        XReferenceEntry firstEntry = new XReferenceEntry(1);
        XReferenceEntry duplicateEntry = new XReferenceEntry(1);

        // Act
        pdfXRefStream.addEntry(firstEntry);
        pdfXRefStream.addEntry(duplicateEntry);

        // Assert
        assertEquals(1, pdfXRefStream.getStreamData().size(), "The duplicate entry should not be added.");
    }

    @Test
    public void testAddEntry_MultipleUniqueEntries_ShouldBeAdded() {
        // Arrange
        XReferenceEntry firstEntry = new XReferenceEntry(1);
        XReferenceEntry secondEntry = new XReferenceEntry(2);
        XReferenceEntry thirdEntry = new XReferenceEntry(3);

        // Act
        pdfXRefStream.addEntry(firstEntry);
        pdfXRefStream.addEntry(secondEntry);
        pdfXRefStream.addEntry(thirdEntry);

        // Assert
        assertEquals(3, pdfXRefStream.getStreamData().size(), "All unique entries should be added to the stream data.");
    }
}