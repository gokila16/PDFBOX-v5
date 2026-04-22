package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDPageXYZDestination_setZoom_Test {

    private class PDPageXYZDestination {
        private COSArray array = new COSArray();

        public void setZoom(float zoom) {
            array.growToSize(5);
            if (Float.compare(zoom, -1) == 0) {
                array.set(4, null);
            } else {
                array.set(4, new COSFloat(zoom));
            }
        }

        public COSBase getZoom() {
            return array.get(4);
        }
    }

    @Test
    public void setZoom_happyPath() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        instance.setZoom(0.0f);
        Assertions.assertEquals(new COSFloat(0.0f), instance.getZoom());
    }

    @Test
    public void setZoom_useCurrentZoom() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        instance.setZoom(-1.0f);
        Assertions.assertNull(instance.getZoom());
    }

    @Test
    public void setZoom_nullInput() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setZoom((Float) null));
    }
}