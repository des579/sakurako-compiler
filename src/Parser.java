
import java.util.ArrayList;

public class Parser {
    public ArrayList<Error> errors = new ArrayList<Error>();

    private ArrayList<Token> tokens;
    private int posCurrent = 0;

    public void parse(ArrayList<Token> tokens) {
        this.reset();
        this.tokens = tokens;
        this.handleGlobalScope();
    }

    private void handleImport() {
        if (!this.match(true, true, "'import' expected", TokenType.IMPORT))
            return;
        if (!this.match(true, true, "module name expected", Token.STRING))
            return;
        if (!this.match(true, true, "';' expected", TokenType.SEMICOLON))
            return;
    }

    private void handleClass() {
    }

    private void handleFunction() {
    }

    private void handleAssign() {
        if (!this.match(true, true, "'=' expected", TokenType.EQUAL))
            return;
    }

    // mathematical and logical expressions 
    private void factor() {
    }
 
    private void handleVariable() {
        if (!this.match(true, true, "'var' expected", TokenType.VAR))
            return;
        if (!this.match(true, true, "identifier expected", TokenType.IDENTIFIER))
            return;
        if (!this.match(true, true, "':' expected", TokenType.COLON))
            return;
        if (this.match(false, TokenType.EQUAL)) {
            this.handleAssign();
        }
        if (!this.match(true, true, "';' expected", TokenType.SEMICOLON))
            return;
    }
    
    // -------- SCOPES ---------
    private void handleGlobalScope() {

    }
    
    private void handleClassScope() {
    }

    private void handleFunctionScope() {
    }

    private void reset() {
        this.errors.clear();
        this.posCurrent = 0;
    }

    private boolean match(boolean consumeToken, boolean createError, String errorMessage, Token ...types) {
        if (this.isAtEnd())
            return false;
        Token t = this.peek();
        for (TokenType type : types) {
            if (t.type != type)
                continue;

            if (consumeToken)
                this.advance();
            return true;
        }
        if (createError)
            this.createError(t, errorMessage);
        return false;
    }

    private boolean match(boolean consumeToken, TokenType ...types) {
        this.match(consumeToken, false, "", types);
    }

    private Token advance() {
        if (this.isAtEnd())
            return this.tokens.get(this.tokens.size() - 1);
        this.posCurrent++;
        return this.tokens.get(this.posCurrent-1);
    }

    private Token peek() {
        if (this.isAtEnd())
            return this.tokens.get(this.tokens.size() - 1);
        return this.tokens.get(this.posCurrent);
    }

    private boolean isAtEnd() {
        return this.posCurrent >= this.tokens.size();
    }

    private void createError(Token token, String message) {
        this.errors.append(new Error(token.line, -1, -1, message));
    }

}


