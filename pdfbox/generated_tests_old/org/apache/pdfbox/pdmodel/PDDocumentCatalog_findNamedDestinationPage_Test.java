package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDDocumentCatalog_findNamedDestinationPage_Test {

    private PDDocumentCatalog documentCatalog;
    private PDNamedDestination namedDestination;

    @BeforeEach
    public void setUp() {
        documentCatalog = Mockito.mock(PDDocumentCatalog.class);
        namedDestination = Mockito.mock(PDNamedDestination.class);
    }

    @Test
    public void testFindNamedDestinationPage_ReturnsPageDestination_WhenDestinationExistsInNamesDict() throws IOException {
        // Arrange
        PDPageDestination expectedPageDestination = new PDPageDestination(); // Assuming this class exists
        String destinationName = "Chapter1";
        
        Mockito.when(namedDestination.getNamedDestination()).thenReturn(destinationName);
        
        PDDocumentNameDictionary namesDict = Mockito.mock(PDDocumentNameDictionary.class);
        PDDestinationNameTreeNode destsTree = Mockito.mock(PDDestinationNameTreeNode.class);
        
        Mockito.when(destsTree.getValue(destinationName)).thenReturn(expectedPageDestination);
        Mockito.when(namesDict.getDests()).thenReturn(destsTree);
        Mockito.when(documentCatalog.getNames()).thenReturn(namesDict);
        
        // Act
        PDPageDestination actualPageDestination = documentCatalog.findNamedDestinationPage(namedDestination);
        
        // Assert
        assertEquals(expectedPageDestination, actualPageDestination, "The returned page destination should match the expected destination.");
    }

    @Test
    public void testFindNamedDestinationPage_ReturnsNull_WhenDestinationDoesNotExist() throws IOException {
        // Arrange
        String destinationName = "NonExistentChapter";
        
        Mockito.when(namedDestination.getNamedDestination()).thenReturn(destinationName);
        
        PDDocumentNameDictionary namesDict = Mockito.mock(PDDocumentNameDictionary.class);
        PDDestinationNameTreeNode destsTree = Mockito.mock(PDDestinationNameTreeNode.class);
        
        Mockito.when(destsTree.getValue(destinationName)).thenReturn(null);
        Mockito.when(namesDict.getDests()).thenReturn(destsTree);
        Mockito.when(documentCatalog.getNames()).thenReturn(namesDict);
        
        // Act
        PDPageDestination actualPageDestination = documentCatalog.findNamedDestinationPage(namedDestination);
        
        // Assert
        assertNull(actualPageDestination, "The returned page destination should be null when the destination does not exist.");
    }
}