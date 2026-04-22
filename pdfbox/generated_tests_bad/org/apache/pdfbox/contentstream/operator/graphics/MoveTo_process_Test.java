import java.awt.geom.Point2D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// This class is a minimal representation of the MoveTo operator for testing purposes.
// It contains the exact 'process' implementation provided in the test plan.
// In a real PDFBox project, MoveTo would likely extend OperatorProcessor.
class MoveTo {
    private final PDFGraphicsStreamEngine context;

    public MoveTo(PDFGraphicsStreamEngine context) {
        this.context = context;
    }

    // This method mimics the behavior of a base class method that provides the graphics context.
    protected PDFGraphicsStreamEngine getGraphicsContext() {
        return context;
    }

    public void process(Operator operator, List<COSBase> operands) throws IOException {
        if (operands.size() < 2) {
            throw new MissingOperand