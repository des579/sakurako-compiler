import java.util.ArrayList;

public class Lexer {
    private String data;
    private int posStart = 0;
    private int posCurrent = 0;

    private int line = 1; // at which line is the lexer currently

    public ArrayList<Token> tokens = new ArrayList<Token>(); 
    public ArrayList<Error> errors = new ArrayList<Error>();

    public void tokenize(String data) {
        this.data = data;
        this.reset();
        this.process();
    }

    private void reset() {
        this.line = 1;
        this.tokens.clear();
        this.errors.clear();
        this.posStart = 0;
        this.posCurrent = 0;
    }

    private void process() {
        while (!this.isAtEnd()) {
            this.posStart = this.posCurrent;
            char ch = this.advance();
            this.processCh(ch);
        }
        this.addToken(TokenType.EOF);
    }

    private void processCh(char ch) {
        switch (ch) {
            // whitespaces
            case ' ':
                break;
            case '\n':
                this.line++;
                break;
            case '\r':
                break;

            // math operators
            case '+':
                this.addToken(TokenType.PLUS);
                break;
            case '-':
                this.addToken(TokenType.MINUS);
                break;
            case '*':
                this.addToken(TokenType.STAR);
                break;
            case '/':
                if (this.peek() == '/')
                    this.handleComment();
                else
                    this.addToken(TokenType.SLASH);
                break;
            case '%':
                this.addToken(TokenType.PERCENT);
                break;

            // string
            case '"':
                this.handleString();
                break;

            // other operators
            case '=':
                if (this.peek() == '=')
                    this.addToken(TokenType.EQUAL_EQUAL);
                else
                    this.addToken(TokenType.EQUAL);
                break;

            // logical
            case '<':
                if (this.peek() == '=')
                    this.addToken(TokenType.LESS_EQUAL);
                else
                    this.addToken(TokenType.LESS);
                break;
            case '>':
                if (this.peek() == '=')
                    this.addToken(TokenType.GREATER_EQUAL);
                else
                    this.addToken(TokenType.GREATER);
                break;
            case '!':
                if (this.peek() == '=')
                    this.addToken(TokenType.BANG_EQUAL);
                else 
                    this.addToken(TokenType.BANG);
                break;

            // parentheses
            case '(':
                this.addToken(TokenType.LP);
                break;
            case ')':
                this.addToken(TokenType.RP);
                break;
            case '[':
                this.addToken(TokenType.LB);
                break;
            case ']':
                this.addToken(TokenType.RB);
                break;
            case '{':
                this.addToken(TokenType.LCB);
                break;
            case '}':
                this.addToken(TokenType.RCB);
                break;

            // other
            case '.':
                this.addToken(TokenType.DOT);
                break;
            case ',':
                this.addToken(TokenType.COMMA);
                break;
            case ':':
                this.addToken(TokenType.COLON);
                break;
            case ';':
                this.addToken(TokenType.SEMICOLON);
                break;

            default:
                this.handleDefault(ch);
                break;
        }
    }

    private void handleString() {
        while (this.peek() != '"')
            this.advance();

        String str = this.data.substring(this.posStart + 1, this.posCurrent);
        this.posCurrent++; // skip "
        this.addToken(TokenType.STRING, str);
    }

    private void handleDefault(char ch) {
        // check if identifier
        if (Character.isAlphabetic(ch) || ch == '_')
            this.handleIdentifier();
        // check if number
        else if (Character.isDigit(ch))
            this.handleNumber();
        // else error
        else
            this.createError("Unexpected character: '" + ch + "'");
    }

    private void handleNumber() {
        int dots = 0;
        while (Character.isDigit(this.peek()) || this.peek() != '.') {
            if (this.peek() == '.')
                dots++;
            else if (dots == 1)
                break;
                
            this.advance();
        }

        String numStr = this.data.substring(this.posStart, this.posCurrent);
        if (dots == 0)
            this.addToken(TokenType.NUMBER_INT, numStr);
        else 
            this.addToken(TokenType.NUMBER_FLOAT, numStr);
    }

    private void handleIdentifier() {
        while (Character.isAlphabetic(this.peek()) || this.peek() == '_' || Character.isDigit(this.peek()))
            this.advance();

        String str = this.data.substring(this.posStart, this.posCurrent);
        TokenType t = TokenType.getTypeFromKeyword(str);
        if (t == null)
            t = TokenType.IDENTIFIER;
        this.addToken(t, str);
    }

    private void createError(String message) {
        this.errors.add(new Error(this.line, -1, -1, message));
    }

    private void handleComment() {
        while (this.peek() != '\n')
            this.advance();
    }

    private void addToken(TokenType type) {
        this.tokens.add(new Token(type, "", this.line));
    }

    private void addToken(TokenType type, String literal) {
        this.tokens.add(new Token(type, literal, this.line));
    }

    private char advance() {
        if (this.isAtEnd())
            return '\0';
        this.posCurrent++;
        return this.data.charAt(this.posCurrent-1);
    }

    private char peek() {
        if (this.isAtEnd())
            return '\0';
        return this.data.charAt(this.posCurrent);
    }

    private boolean isAtEnd() {
        return this.posCurrent >= this.data.length();
    }

}
