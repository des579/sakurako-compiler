import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] argv) throws IOException {
        if (argv.length < 1) {
            System.err.println("Usage: sakurako <file.sak>");
            System.exit(64);
        }

        String filename = argv[0];
        String data = Files.readString(Path.of(filename));

        System.out.println("Lexer");
        Lexer lexer = new Lexer();
        Parser parser = new Parser();
        NodePrinter nodePrinter = new NodePrinter();

        lexer.tokenize(data);

        for (Error error : lexer.errors) {
            System.out.println("  ERROR: " + error.message);
            return;
        }

        for (Token token : lexer.tokens) {
            System.out.println("  Token: " + token.type + " " + token.literal);
        }

        System.out.println("Parser");
        parser.parse(lexer.tokens);

        for (Error error : parser.errors) {
            System.out.println("  ERROR: " + error.message);
            return;
        }

        System.out.println(nodePrinter.print(parser.programNode));

    }
}
