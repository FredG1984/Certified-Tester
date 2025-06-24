package main.java.factory;

import main.java.writer.*;

import java.nio.file.Path;

public class WriterFactory {

    public static TruthTableWriter getWriter(Path out) {
        String lower = out.getFileName().toString().toLowerCase();
        if (lower.endsWith(".md") || lower.endsWith(".markdown")) return new MarkdownWriter();
        if (lower.endsWith(".csv")) return new CsvWriter();
        throw new IllegalArgumentException("Kein Writer für Dateityp: " + out);
    }
}

