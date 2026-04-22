package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSignDesigner_adjustForRotation_Test {

    @Test
    public void adjustForRotationWith90Degrees() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        instance.setRotation(90); 
        instance.setXAxis(100); 
        instance.setYAxis(150); 
        instance.setPageHeight(500); 
        instance.setPageWidth(400); 
        instance.setImageWidth(200); 
        instance.setImageHeight(100); 

        PDVisibleSignDesigner result = instance.adjustForRotation();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(150, result.getXAxis()); // TODO: Set expected values
        Assertions.assertEquals(300, result.getYAxis()); // TODO: Set expected values
        Assertions.assertEquals(new AffineTransform(0, 0.5, -2, 0, 200, 0), result.getAffineTransform()); // TODO: Set expected values
    }

    @Test
    public void adjustForRotationWith180Degrees() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        instance.setRotation(180); 
        instance.setXAxis(100); 
        instance.setYAxis(150); 
        instance.setPageHeight(500); 
        instance.setPageWidth(400); 
        instance.setImageWidth(200); 
        instance.setImageHeight(100); 

        PDVisibleSignDesigner result = instance.adjustForRotation();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(200, result.getXAxis()); // TODO: Set expected values
        Assertions.assertEquals(350, result.getYAxis()); // TODO: Set expected values
        Assertions.assertEquals(new AffineTransform(-1, 0, 0, -1, 200, 100), result.getAffineTransform()); // TODO: Set expected values
    }

    @Test
    public void adjustForRotationWithNullInput() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.adjustForRotation());
    }
}