import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Minimal mock classes to make the test compilable without external PDFBox dependencies
// and to allow overriding internal behavior as per test plan.
// These classes mimic the necessary structure of their PDFBox counterparts.
// These mocks are made public and include methods required by the method under test
// or indicated by the compilation errors for other test files, assuming they are
// meant to be part of the test environment.

// COSObjectKey mock class, made public and implementing Comparable
public class COSObjectKey implements Comparable<COSObjectKey> {
    private final long objNum;
    private final long genNum;

    public COSObjectKey(long objNum, long genNum) {
        this.objNum = objNum;
        this.genNum = genNum;
    }

    // Added methods based on compilation errors for COSObjectKeyTest.java
    public long getNumber() {
        return objNum;
    }

    public long getGeneration() {
        return genNum;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;