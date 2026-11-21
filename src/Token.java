
public class Token {
    public TokenType type;
    public String literal; // used for identifiers and numbers

    public int line; // which line does the token belong to

    public Token(TokenType type, String literal, int line) {
        this.type = type;
        this.literal = literal;
        this.line = line;
    }
}


