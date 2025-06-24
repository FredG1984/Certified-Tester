// TruthTableWriter.java
package main.java.writer;

import main.java.model.TruthTable;

import java.io.IOException;
import java.nio.file.Path;

public interface TruthTableWriter {
    void write(TruthTable table, Path outFile) throws IOException;
}

