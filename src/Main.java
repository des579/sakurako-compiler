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

        Lexer lexer = new Lexer(data);

        for (Error error : lexer.errors) {
            System.out.println("ERROR: " + error.message);
        }

        for (Token token : lexer.tokens) {
            System.out.println("Token: " + token.type + " " + token.literal);
        }

        System.out.println("Hello world");
    }
}
