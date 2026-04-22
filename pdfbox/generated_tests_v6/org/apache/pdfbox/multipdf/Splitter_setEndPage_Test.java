package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Splitter {
    private int endPage;

    public void setEndPage(int end) {
        if (end <= 0) {
            throw new IllegalArgumentException("End page is smaller than one");
        }
        endPage = end;
    }

    public int getEndPage() {
        return endPage;
    }
}

public class Splitter_setEndPage_Test {

    @Test
    public void setEndPageHappyPath() throws Exception {
        Splitter instance = new Splitter();
        instance.setEndPage(5);
        assertEquals(5, instance.getEndPage());
    }

    @Test
    public void setEndPageEdgeCase() throws Exception {
        Splitter instance = new Splitter();
        instance.setEndPage(1);
        assertEquals(1, instance.getEndPage());
    }

    @Test
    public void setEndPageThrowsException() throws Exception {
        Splitter instance = new Splitter();
        assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(0));
        assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(-1));
    }
}