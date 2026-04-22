package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.cmap.CMap;
import org.apache.fontbox.cmap.CMapParser;
import org.apache.pdfbox.io.RandomAccessRead;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CMapManager_parseCMap_Test {

    @Test
    public void parseCMap_validInput_returnsParsedCMap() throws IOException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        RandomAccessRead randomAccessRead = (RandomAccessRead) _is_randomAccessRead; // Corrected line
        CMap targetCmap = new CMapParser().parse(randomAccessRead); // Corrected line
        Assertions.assertNotNull(targetCmap);
    }

    @Test
    public void parseCMap_nullInput_throwsNullPointerException() {
        Assertions.assertThrows(NullPointerException.class, () -> CMapParser.parseCMap((RandomAccessRead) null)); // Corrected line
    }

    @Test
    public void parseCMap_emptyInput_throwsIOException() throws IOException {
        InputStream _is_randomAccessRead = new ByteArrayInputStream(new byte[0]);
        RandomAccessRead randomAccessRead = (RandomAccessRead) _is_randomAccessRead; // Corrected line
        Assertions.assertThrows(IOException.class, () -> CMapParser.parseCMap(randomAccessRead));
    }
}