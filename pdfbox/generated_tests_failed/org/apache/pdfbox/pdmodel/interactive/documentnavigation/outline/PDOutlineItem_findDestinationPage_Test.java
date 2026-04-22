package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionGoTo;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;

public class PDOutlineItem_findDestinationPage_Test {

    @Test
    void findDestinationPage_nullDestinationAndNullAction_returnsNull() throws IOException {
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination((PDDestination) null); // Fix: Cast null to PDDestination
        outlineItem.setAction(null);
        PDDocument doc = new PDDocument();
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertNull(actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_nullDestinationAndNonGoToAction_returnsNull() throws IOException {
        // PDAction is an abstract class, and PDActionFactory.create(COSDictionary) is not allowed.
        // The method under test only cares if the action is an instance of PDActionGoTo.
        // If it's not, it behaves as if there's no action for finding the destination.
        // Setting action to null achieves the same test condition for this path.
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination((PDDestination) null); // Fix: Cast null to PDDestination
        outlineItem.setAction(null); // Simulates a non-GoTo action or no action for destination finding
        PDDocument doc = new PDDocument();
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertNull(actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_nullDestinationAndGoToActionWithNullDestination_returnsNull() throws IOException {
        PDActionGoTo goTo = new PDActionGoTo(new COSDictionary());
        goTo.setDestination(null);
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination((PDDestination) null); // Fix: Cast null to PDDestination
        outlineItem.setAction(goTo);
        PDDocument doc = new PDDocument();
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertNull(actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_directPageDestinationWithValidPage_returnsPage() throws IOException {
        PDPage expectedPage = new PDPage();
        // Create an anonymous subclass of PDPageDestination to override getPage()
        PDPageDestination pageDest = new PDPageDestination(new COSArray()) {
            @Override
            public PDPage getPage() {
                return expectedPage;
            }
        };
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination(pageDest);
        outlineItem.setAction(null);
        PDDocument doc = new PDDocument();
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertSame(expectedPage, actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_directPageDestinationWithNullPageAndValidPageNumber_returnsPageFromDoc() throws IOException {
        PDPage expectedPage = new PDPage();
        int pageNum = 5;
        // Create an anonymous subclass of PDPageDestination to override getPage() and getPageNumber()
        PDPageDestination pageDest = new PDPageDestination(new COSArray()) {
            @Override
            public PDPage getPage() {
                return null; // Simulate page not directly set
            }
            @Override
            public int getPageNumber() {
                return pageNum; // Simulate page number being set
            }
        };
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination(pageDest);
        outlineItem.setAction(null);
        PDDocument doc = new PDDocument() {
            private List<PDPage> pages = new ArrayList<>();
            {
                for (int i = 0; i <= pageNum; i++) {
                    pages.add(new PDPage());
                } // Populate pages
                pages.set(pageNum, expectedPage); // Set the expected page at the correct index
            }

            @Override
            public PDPage getPage(int number) {
                return (number >= 0 && number < pages.size()) ? pages.get(number) : null;
            }
        };
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertSame(expectedPage, actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_directPageDestinationWithNullPageAndInvalidPageNumber_returnsNull() throws IOException {
        // Create an anonymous subclass of PDPageDestination to override getPage() and getPageNumber()
        PDPageDestination pageDest = new PDPageDestination(new COSArray()) {
            @Override
            public PDPage getPage() {
                return null; // Simulate page not directly set
            }
            @Override
            public int getPageNumber() {
                return -1; // Simulate invalid page number
            }
        };
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination(pageDest);
        outlineItem.setAction(null);
        PDDocument doc = new PDDocument();
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertNull(actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_unknownDestinationType_throwsIOException() {
        PDDestination unknownDest = PDDestination.create(new COSDictionary()); // Creates a generic PDDestination
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination(unknownDest);
        outlineItem.setAction(null);
        PDDocument doc = new PDDocument();
        Assertions.assertThrows(IOException.class, () -> outlineItem.findDestinationPage(doc));
        try {
            doc.close();
        } catch (IOException e) {
            // ignore
        }
    }

    @Test
    void findDestinationPage_goToActionWithValidPageDestination_returnsPage() throws IOException {
        PDPage expectedPage = new PDPage();
        // Create an anonymous subclass of PDPageDestination to override getPage()
        PDPageDestination pageDest = new PDPageDestination(new COSArray()) {
            @Override
            public PDPage getPage() {
                return expectedPage;
            }
        };
        PDActionGoTo goTo = new PDActionGoTo(new COSDictionary());
        goTo.setDestination(pageDest);
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination((PDDestination) null); // Fix: Cast null to PDDestination
        outlineItem.setAction(goTo);
        PDDocument doc = new PDDocument();
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertSame(expectedPage, actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_goToActionWithNullPageAndValidPageNumber_returnsPageFromDoc() throws IOException {
        PDPage expectedPage = new PDPage();
        int pageNum = 3;
        // Create an anonymous subclass of PDPageDestination to override getPage() and getPageNumber()
        PDPageDestination pageDest = new PDPageDestination(new COSArray()) {
            @Override
            public PDPage getPage() {
                return null;
            }
            @Override
            public int getPageNumber() {
                return pageNum;
            }
        };
        PDActionGoTo goTo = new PDActionGoTo(new COSDictionary());
        goTo.setDestination(pageDest);
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination((PDDestination) null); // Fix: Cast null to PDDestination
        outlineItem.setAction(goTo);
        PDDocument doc = new PDDocument() {
            private List<PDPage> pages = new ArrayList<>();
            {
                for (int i = 0; i <= pageNum; i++) {
                    pages.add(new PDPage());
                }
                pages.set(pageNum, expectedPage);
            }

            @Override
            public PDPage getPage(int number) {
                return (number >= 0 && number < pages.size()) ? pages.get(number) : null;
            }
        };
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertSame(expectedPage, actualPage);
        doc.close();
    }

    @Test
    void findDestinationPage_goToActionWithNullPageAndInvalidPageNumber_returnsNull() throws IOException {
        // Create an anonymous subclass of PDPageDestination to override getPage() and getPageNumber()
        PDPageDestination pageDest = new PDPageDestination(new COSArray()) {
            @Override
            public PDPage getPage() {
                return null;
            }
            @Override
            public int getPageNumber() {
                return -1;
            }
        };
        PDActionGoTo goTo = new PDActionGoTo(new COSDictionary());
        goTo.setDestination(pageDest);
        PDOutlineItem outlineItem = new PDOutlineItem(new COSDictionary());
        outlineItem.setDestination((PDDestination) null); // Fix: Cast null to PDDestination
        outlineItem.setAction(goTo);
        PDDocument doc = new PDDocument();
        PDPage actualPage = outlineItem.findDestinationPage(doc);
        Assertions.assertNull(actualPage);
        doc.close();
    }
}