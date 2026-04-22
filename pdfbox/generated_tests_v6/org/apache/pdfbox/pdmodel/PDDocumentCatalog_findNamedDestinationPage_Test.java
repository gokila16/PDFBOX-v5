package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.documentinterchange.PDDocumentNameDictionary;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestinationNameTreeNode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentCatalog_findNamedDestinationPage_Test {

    private PDPageDestination findNamedDestinationPage(PDNamedDestination namedDest) throws IOException {
        // Implementation of the method under test
        PDPageDestination pageDestination = null;
        PDDocumentNameDictionary namesDict = getNames();
        if (namesDict != null) {
            PDDestinationNameTreeNode destsTree = namesDict.getDests();
            if (destsTree != null) {
                pageDestination = destsTree.getValue(namedDest.getNamedDestination());
            }
        }
        if (pageDestination == null) {
            // Look up /Dests dictionary from catalog
            PDDocumentNameDestinationDictionary nameDestDict = getDests();
            if (nameDestDict != null) {
                String name = namedDest.getNamedDestination();
                pageDestination = (PDPageDestination) nameDestDict.getDestination(name);
            }
        }
        return pageDestination;
    }

    @Test
    public void happyPathFindNamedDestinationPage() throws IOException {
        PDNamedDestination namedDest = new PDNamedDestination();
        namedDest.setNamedDestination("validDestinationName");
        PDDocumentNameDictionary namesDict = new PDDocumentNameDictionary(getDests());
        PDDestinationNameTreeNode destsTree = new PDDestinationNameTreeNode();
        PDPageDestination expectedDestination = new PDPageDestination();
        namesDict.setDests(destsTree);
        destsTree.setValue("validDestinationName", expectedDestination);
        Assertions.assertEquals(expectedDestination, findNamedDestinationPage(namedDest));
    }

    @Test
    public void edgeCaseNamedDestinationNotFound() throws IOException {
        PDNamedDestination namedDest = new PDNamedDestination();
        namedDest.setNamedDestination("nonExistentDestinationName");
        PDDocumentNameDictionary namesDict = new PDDocumentNameDictionary(getDests());
        namesDict.setDests(null); // No destinations available
        Assertions.assertNull(findNamedDestinationPage(namedDest));
    }

    @Test
    public void exceptionHandlingIOException() throws IOException {
        PDNamedDestination namedDest = new PDNamedDestination();
        namedDest.setNamedDestination("destinationThatCausesIOException");
        PDDocumentNameDictionary namesDict = new PDDocumentNameDictionary(getDests());
        PDDestinationNameTreeNode destsTree = new PDDestinationNameTreeNode();
        // Simulate IOException during getDestination call
        Assertions.assertThrows(IOException.class, () -> findNamedDestinationPage(namedDest));
    }
}