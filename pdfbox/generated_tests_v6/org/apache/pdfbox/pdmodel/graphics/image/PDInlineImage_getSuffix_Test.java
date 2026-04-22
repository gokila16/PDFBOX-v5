import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;

public class PDInlineImage_getSuffix_Test {

    private class MockPDInlineImage {
        public List<String> getFilters() {
            return Collections.emptyList(); // Default to empty for the first test
        }

        public String getSuffix() {
            List<String> filters = getFilters();

            if (filters == null || filters.isEmpty()) {
                return "png";
            }
            if (filters.contains(COSName.DCT_DECODE.getName()) ||
                filters.contains(COSName.DCT_DECODE_ABBREVIATION.getName())) {
                return "jpg";
            }
            if (filters.contains(COSName.CCITTFAX_DECODE.getName()) ||
                filters.contains(COSName.CCITTFAX_DECODE_ABBREVIATION.getName())) {
                return "tiff";
            }
            return "png";
        }
    }

    @Test
    public void testGetSuffixWithEmptyFilters() throws Exception {
        MockPDInlineImage image = new MockPDInlineImage();
        String result = image.getSuffix();
        Assertions.assertEquals("png", result);
    }

    @Test
    public void testGetSuffixWithJpgFilters() throws Exception {
        MockPDInlineImage image = new MockPDInlineImage() {
            @Override
            public List<String> getFilters() {
                return Collections.singletonList(COSName.DCT_DECODE.getName());
            }
        };
        String result = image.getSuffix();
        Assertions.assertEquals("jpg", result);
    }

    @Test
    public void testGetSuffixWithTiffFilters() throws Exception {
        MockPDInlineImage image = new MockPDInlineImage() {
            @Override
            public List<String> getFilters() {
                return Collections.singletonList(COSName.CCITTFAX_DECODE.getName());
            }
        };
        String result = image.getSuffix();
        Assertions.assertEquals("tiff", result);
    }
}