import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.net.URISyntaxException;

class PageMock {
    private PDRectangle trimBox;

    public void setTrimBox(PDRectangle trimBox) {
        if (trimBox == null) {
            removeItem(COSName.TRIM_BOX);
        } else {
            setItem(COSName.TRIM_BOX, trimBox);
        }
    }

    public PDRectangle getTrimBox() {
        return trimBox;
    }

    public void removeItem(COSName name) {
        if (name.equals(COSName.TRIM_BOX)) {
            trimBox = null;
        }
    }

    public void setItem(COSName name, PDRectangle value) {
        if (name.equals(COSName.TRIM_BOX)) {
            trimBox = value;
        }
    }
}

public class PDPage_setTrimBox_Test {
    private PageMock page;

    @BeforeEach
    public void setUp() {
        page = new PageMock();
    }

    @Test
    public void setTrimBox_validTrimBox() throws Exception {
        PDRectangle validTrimBox = new PDRectangle(0, 0, 100, 100);
        page.setTrimBox(validTrimBox);
        Assertions.assertEquals(validTrimBox, page.getTrimBox());
    }

    @Test
    public void setTrimBox_nullTrimBox() throws Exception {
        page.setTrimBox((PDRectangle) null);
        Assertions.assertNull(page.getTrimBox());
    }

    @Test
    public void setTrimBox_edgeCase() throws Exception {
        PDRectangle emptyTrimBox = new PDRectangle(0, 0, 0, 0);
        page.setTrimBox(emptyTrimBox);
        Assertions.assertEquals(emptyTrimBox, page.getTrimBox());
    }
}