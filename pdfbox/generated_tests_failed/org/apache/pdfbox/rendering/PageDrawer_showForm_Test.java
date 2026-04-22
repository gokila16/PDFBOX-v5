package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDStream;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup.RenderState;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDOptionalContentProperties;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.apache.pdfbox.rendering.PageDrawer;
import org.apache.pdfbox.rendering.PageDrawerParameters;
import java.io.IOException;

public class PageDrawer_showForm_Test {

    @Test
    public void showFormWhenOCGIsHiddenReturnsEarly() throws IOException {
        // Setup:
        PDPage page = new PDPage();
        Graphics2D graphics = (Graphics2D) null;
        PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
        PageDrawer instance = new PageDrawer(parameters);
        GeneralPath initialLinePath = new GeneralPath();
        initialLinePath.moveTo(1, 1);
        instance.linePath = initialLinePath; // Assuming linePath is accessible for testing
        PDOptionalContentGroup ocg = new PDOptionalContentGroup("testOCG");
        PDOptionalContentProperties ocp = new PDOptionalContentProperties(new COSDictionary());
        ocp.setRenderState(RenderState.OFF);
        PDGraphicsState graphicsState = instance.getGraphicsState();
        graphicsState.setOptionalContentProperties(ocp);
        PDFormXObject form = new PDFormXObject((PDStream) null);
        ((PDXObject) form).setOptionalContent(ocg);

        // Method calls:
        instance.showForm(form);

        // Assertions:
        Assertions.assertEquals(initialLinePath, instance.linePath);
    }

    @Test
    public void showFormWhenOCGIsNotHiddenAndContentIsRendered() throws IOException {
        // Setup:
        PDPage page = new PDPage();
        Graphics2D graphics = (Graphics2D) null;
        PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
        PageDrawer instance = new PageDrawer(parameters);
        GeneralPath initialLinePath = new GeneralPath();
        initialLinePath.moveTo(1, 1);
        instance.linePath = initialLinePath; // Assuming linePath is accessible for testing
        PDOptionalContentGroup ocg = new PDOptionalContentGroup("testOCG");
        PDOptionalContentProperties ocp = new PDOptionalContentProperties(new COSDictionary());
        ocp.setRenderState(RenderState.ON);
        PDGraphicsState graphicsState = instance.getGraphicsState();
        graphicsState.setOptionalContentProperties(ocp);
        graphicsState.setRenderingMode(RenderingMode.FILL);
        PDFormXObject form = new PDFormXObject((PDStream) null);
        ((PDXObject) form).setOptionalContent(ocg);

        // Method calls:
        instance.showForm(form);

        // Assertions:
        Assertions.assertEquals(initialLinePath, instance.linePath);
    }

    @Test
    public void showFormWhenOCGIsNotHiddenAndContentIsNotRendered() throws IOException {
        // Setup:
        PDPage page = new PDPage();
        Graphics2D graphics = (Graphics2D) null;
        PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
        PageDrawer instance = new PageDrawer(parameters);
        GeneralPath initialLinePath = new GeneralPath();
        initialLinePath.moveTo(1, 1);
        instance.linePath = initialLinePath; // Assuming linePath is accessible for testing
        PDOptionalContentGroup ocg = new PDOptionalContentGroup("testOCG");
        PDOptionalContentProperties ocp = new PDOptionalContentProperties(new COSDictionary());
        ocp.setRenderState(RenderState.ON);
        PDGraphicsState graphicsState = instance.getGraphicsState();
        graphicsState.setOptionalContentProperties(ocp);
        graphicsState.setRenderingMode(RenderingMode.NEITHER);
        PDFormXObject form = new PDFormXObject((PDStream) null);
        ((PDXObject) form).setOptionalContent(ocg);

        // Method calls:
        instance.showForm(form);

        // Assertions:
        Assertions.assertEquals(initialLinePath, instance.linePath);
    }
}