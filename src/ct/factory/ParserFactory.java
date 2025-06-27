package ct.factory;


import ct.parser.CsvParser;
import ct.parser.MarkdownParser;
import ct.parser.TruthTableParser;

public class ParserFactory {

    public static TruthTableParser getParser(String path) {
        String lower = path.toLowerCase();
        if (lower.endsWith(".md") || lower.endsWith(".markdown")) return new MarkdownParser();
        if (lower.endsWith(".csv")) return new CsvParser();
        throw new IllegalArgumentException("Kein Parser für Dateityp: " + path);
    }
}
