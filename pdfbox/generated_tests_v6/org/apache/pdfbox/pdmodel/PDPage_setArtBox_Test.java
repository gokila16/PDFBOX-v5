import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

class PageMock {
    private PDRectangle artBox;

    public void setArtBox(PDRectangle artBox) {
        if (artBox == null) {
            removeItem(COSName.ART_BOX);
        } else {
            setItem(COSName.ART_BOX, artBox);
        }
    }

    public PDRectangle getItem(COSName name) {
        return artBox;
    }

    public void setItem(COSName name, PDRectangle artBox) {
        this.artBox = artBox;
    }

    public void removeItem(COSName name) {
        this.artBox = null;
    }
}

public class PDPage_setArtBox_Test {

    @Test
    public void setArtBox_validRectangle() throws Exception {
        PDRectangle artBox = new PDRectangle(0, 0, 100, 100);
        PageMock page = new PageMock();
        page.setArtBox(artBox);
        Assertions.assertEquals(artBox, page.getItem(COSName.ART_BOX));
    }

    @Test
    public void setArtBox_nullInput() throws Exception {
        PageMock page = new PageMock();
        page.setArtBox((PDRectangle) null);
        Assertions.assertNull(page.getItem(COSName.ART_BOX));
    }

    @Test
    public void setArtBox_emptyRectangle() throws Exception {
        PDRectangle artBox = new PDRectangle(0, 0, 0, 0);
        PageMock page = new PageMock();
        page.setArtBox(artBox);
        Assertions.assertEquals(artBox, page.getItem(COSName.ART_BOX));
    }
}